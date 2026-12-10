// Rastreo de toda la web en un navegador real: sigue los enlaces desde la portada como visitante, como jugador y
// como creador, y en cada página comprueba lo que las pruebas de MockMvc no ven.
// En local, con la aplicación arrancada con los datos de demostración (DEMO_DATOS=true):
//   cd a11y && npm install && node rastreo.js
//
// En cada página:
// - responde sin error (ni la página ni sus estilos, scripts o imágenes propias) y no escribe errores en la consola
//   (ahí salen también los bloqueos de la política de seguridad, CSP);
// - tiene un h1, un main, ningún id repetido, ninguna imagen sin alt y, con sesión, el token CSRF en cada POST;
// - pasa axe con las reglas de WCAG 2.1 A y AA y las de buenas prácticas, con colores claros y oscuros;
// - no tiene desplazamiento lateral a 320, 375, 768 ni 1280 px.
// Solo hace peticiones GET y no sigue /logout, /tema, los clics de anuncios ni las descargas: no cambia datos.
// De cada tipo de dirección con número (/equipos/7, /equipos/8…) visita como mucho MUESTRAS.
const { chromium } = require('playwright');
const { default: AxeBuilder } = require('@axe-core/playwright');

const BASE = process.env.BASE_URL || 'http://localhost:8080';
const MUESTRAS = Number(process.env.MUESTRAS || 3);
const QUIENES = {
    visitante: null,
    jugador: ['usuario@apuestas.es', process.env.USUARIO_PASSWORD || 'usuario123'],
    creador: ['creador@apuestas.es', process.env.CREADOR_PASSWORD || 'creador123'],
};
const NO_SEGUIR = /^\/(logout|tema|h2-console|anuncios\/\d+\/ir)|exportar/;
const ANCHOS = [320, 375, 768];

const fallos = [];
const fallo = (quien, ruta, que) => { fallos.push(`[${quien}] ${ruta}: ${que}`); console.log(`  ✗ [${quien}] ${ruta}: ${que}`); };

async function entrar(pagina, [email, password]) {
    await pagina.goto(BASE + '/login');
    await pagina.fill('input[name=email]', email);
    await pagina.fill('input[name=password]', password);
    await Promise.all([pagina.waitForNavigation(), pagina.click('main button[type=submit]')]);
}

async function conAxe(pagina, quien, ruta, modo) {
    const { violations } = await new AxeBuilder({ page: pagina })
        .withTags(['wcag2a', 'wcag2aa', 'wcag21a', 'wcag21aa', 'best-practice']).analyze();
    for (const v of violations) {
        fallo(quien, ruta, `axe (${modo}) ${v.id} (${v.impact}) en ${v.nodes.length} sitios, p. ej. ${v.nodes[0].target.join(' ')}`);
    }
}

/** Lo que se puede mirar en el propio documento, sin axe. */
const estructura = () => {
    const ids = {};
    document.querySelectorAll('[id]').forEach(e => { ids[e.id] = (ids[e.id] || 0) + 1; });
    return {
        h1: document.querySelectorAll('h1').length,
        main: document.querySelectorAll('main').length,
        repetidos: Object.keys(ids).filter(id => ids[id] > 1),
        sinAlt: [...document.images].filter(i => !i.hasAttribute('alt')).length,
        sinCsrf: [...document.forms].filter(f => f.method.toLowerCase() === 'post' && !f.querySelector('input[name=_csrf]')).length,
        sobra: document.documentElement.scrollWidth - document.documentElement.clientWidth,
        enlaces: [...document.querySelectorAll('a[href]')].map(a => a.getAttribute('href')),
    };
};

async function rastrear(navegador, quien, credenciales) {
    const ctx = await navegador.newContext({ viewport: { width: 1280, height: 900 } });
    const pagina = await ctx.newPage();
    let ruta = '';
    pagina.on('console', m => { if (m.type() === 'error') { fallo(quien, ruta, 'consola: ' + m.text().slice(0, 200)); } });
    pagina.on('pageerror', e => fallo(quien, ruta, 'error de JavaScript: ' + e.message.slice(0, 200)));
    pagina.on('response', r => {
        if (r.status() >= 400 && r.url().startsWith(BASE) && r.url() !== BASE + ruta) {
            fallo(quien, ruta, `${r.status()} en ${r.url().slice(BASE.length)}`);
        }
    });
    if (credenciales) {
        await entrar(pagina, credenciales);
    }

    const pendientes = ['/'];
    const vistas = new Set(pendientes);
    const porTipo = {};
    const visitadas = [];
    while (pendientes.length) {
        ruta = pendientes.shift();
        const respuesta = await pagina.goto(BASE + ruta);
        if (respuesta.status() >= 400) {
            fallo(quien, ruta, 'HTTP ' + respuesta.status());
            continue;
        }
        visitadas.push(ruta);
        const e = await pagina.evaluate(estructura);
        e.h1 === 1 || fallo(quien, ruta, `${e.h1} h1`);
        e.main === 1 || fallo(quien, ruta, `${e.main} main`);
        e.repetidos.length && fallo(quien, ruta, 'id repetidos: ' + e.repetidos.join(', '));
        e.sinAlt && fallo(quien, ruta, `${e.sinAlt} imágenes sin alt`);
        // Sin sesión, los formularios que exigen entrar no llevan token a propósito (no se crea sesión al pintar)
        credenciales && e.sinCsrf && fallo(quien, ruta, `${e.sinCsrf} formularios POST sin token CSRF`);
        e.sobra > 1 && fallo(quien, ruta, `${e.sobra} px de desplazamiento lateral a 1280 px`);
        await conAxe(pagina, quien, ruta, 'claro');
        for (let enlace of e.enlaces) {
            enlace = (enlace || '').split('#')[0];
            if (!enlace.startsWith('/') || enlace.startsWith('//') || NO_SEGUIR.test(enlace) || vistas.has(enlace)) {
                continue;
            }
            const tipo = enlace.replace(/\d+/g, 'N').replace(/\?.*/, '?');
            porTipo[tipo] = (porTipo[tipo] || 0) + 1;
            if (porTipo[tipo] <= MUESTRAS) {
                vistas.add(enlace);
                pendientes.push(enlace);
            }
        }
    }

    await ctx.addCookies([{ name: 'tema', value: 'oscuro', url: BASE }]);
    for (ruta of visitadas) {
        await pagina.goto(BASE + ruta);
        await conAxe(pagina, quien, ruta, 'oscuro');
    }
    for (const ancho of ANCHOS) {
        await pagina.setViewportSize({ width: ancho, height: 700 });
        for (ruta of visitadas) {
            await pagina.goto(BASE + ruta);
            const sobra = await pagina.evaluate(() => document.documentElement.scrollWidth - document.documentElement.clientWidth);
            sobra > 1 && fallo(quien, ruta, `${sobra} px de desplazamiento lateral a ${ancho} px`);
        }
    }
    await ctx.close();
    console.log(`  ${quien}: ${visitadas.length} páginas`);
    return visitadas.length;
}

(async () => {
    const navegador = await chromium.launch();
    let total = 0;
    for (const [quien, credenciales] of Object.entries(QUIENES)) {
        total += await rastrear(navegador, quien, credenciales);
    }
    await navegador.close();
    console.log(fallos.length ? `\n${fallos.length} problemas en ${total} páginas` : `\n${total} páginas sin problemas`);
    process.exit(fallos.length ? 1 : 0);
})().catch(e => { console.error(e); process.exit(1); });
