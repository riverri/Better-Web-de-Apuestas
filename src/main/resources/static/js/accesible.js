// Accesibilidad (HU-98, CA-98.4): cada mensaje de error de un formulario queda asociado a su campo,
// para que el lector de pantalla lo lea al llegar al campo y lo marque como no válido.
// Solo añade atributos: si el navegador no ejecuta JavaScript, el formulario funciona igual.
document.addEventListener('DOMContentLoaded', function () {
    var n = 0;
    document.querySelectorAll('.error-campo').forEach(function (error) {
        if (!error.textContent.trim()) {
            return;
        }
        // El campo es el anterior en el formulario (saltando las ayudas y otros mensajes)
        var campo = error.previousElementSibling;
        while (campo && !campo.matches('input, select, textarea, fieldset')) {
            campo = campo.previousElementSibling;
        }
        if (!campo) {
            return;
        }
        if (!error.id) {
            error.id = 'error-campo-' + (++n);
        }
        var previos = campo.getAttribute('aria-describedby');
        campo.setAttribute('aria-describedby', previos ? previos + ' ' + error.id : error.id);
        campo.setAttribute('aria-invalid', 'true');
    });
});

// Las tablas anchas van en una región con desplazamiento que se alcanza con el teclado. Todas llevan el mismo
// nombre genérico, y en una página con varias el lector de pantalla las lista como regiones idénticas: aquí cada
// una toma el nombre del título que tiene encima («Tabla «Historial» (se puede desplazar a lo ancho)»).
document.addEventListener('DOMContentLoaded', function () {
    var usados = {};
    document.querySelectorAll('.tabla[role="region"]').forEach(function (region) {
        // El título más cercano por encima: un hermano anterior o, si no, el de la sección que la contiene
        var titulo = null;
        for (var nodo = region; nodo && !titulo && !nodo.matches('main'); nodo = nodo.parentElement) {
            for (var previo = nodo.previousElementSibling; previo && !titulo; previo = previo.previousElementSibling) {
                titulo = previo.matches('h1, h2, h3, h4') ? previo : previo.querySelector('h1, h2, h3, h4');
            }
        }
        var texto = titulo && titulo.textContent.replace(/\s+/g, ' ').trim();
        if (!texto) {
            return;
        }
        usados[texto] = (usados[texto] || 0) + 1;
        var nombre = usados[texto] > 1 ? texto + ' ' + usados[texto] : texto;
        region.setAttribute('aria-label', 'Tabla «' + nombre + '» (se puede desplazar a lo ancho)');
    });
});
