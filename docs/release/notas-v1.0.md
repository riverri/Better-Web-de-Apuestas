# Better v1.0 · Entrega final

Versión que se entrega el 18/12/2026 en **Ingeniería del Software I** (doble grado Informática–Matemáticas, UCM, curso 2026/27). Es el estado de `main` al cerrar el proyecto, después de cinco sprints (19/09 – 01/12) y del cierre para la entrega.

## Qué es Better

Una web donde los usuarios apuestan con **moneditas virtuales, sin dinero real**, sobre eventos deportivos. Las cuotas las calcula un algoritmo propio a partir de la calidad y la forma de cada equipo y del volumen apostado. Las moneditas sirven para apostar y son también la puntuación del ranking. La visión completa está en [vision.md](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/requisitos/vision.md).

Está hecha con Java 21, Spring Boot, Spring Security, Thymeleaf, Spring Data JPA, Flyway y Maven, con H2 en local y PostgreSQL en el servidor.

## Qué incluye

El detalle, página a página y con sus historias, está en la tabla [Funcionalidades disponibles](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/README.md#funcionalidades-disponibles) del README.

- **Apuestas deportivas.** Catálogo público por deporte (fútbol, baloncesto, tenis, F1 y MotoGP) con buscador. Apuesta simple, combinadas en un boleto y apuestas a largo plazo (Balón de Oro, campeón de liga…). En fútbol, además del 1X2: doble oportunidad, más/menos de 2,5 goles y ambos marcan. Supercuota, alertas de cuota y gráfico de la evolución de las cuotas. Las apuestas se resuelven y se pagan solas al introducir el resultado, y se pueden cancelar, cambiar de importe o cobrar antes de tiempo (cash-out).
- **Equipos y estadísticas.** Ficha de cada equipo con plantilla, alineación probable, últimos resultados, racha y gráfico de evolución; cara a cara entre los dos equipos de un partido; equipos favoritos.
- **Datos reales.** Partidos, resultados y plantillas de LaLiga y la Champions con la API de football-data.org. Sin la clave de la API, la aplicación arranca con partidos ya cargados.
- **Cuenta.** Registro con verificación del correo, inicio de sesión, recuperar la contraseña, recordar el navegador, cambio de nombre, de contraseña y de correo, movimientos del saldo, recarga gratuita, juego responsable (límites y pausa), exportar apuestas y movimientos en CSV y eliminar la cuenta.
- **Competir con otros.** Ranking general y por tipo de juego, perfil público con logros, ligas privadas y públicas con su clasificación, retos 1 contra 1 y bloqueos entre los miembros de una liga.
- **Otros juegos con moneditas.** Casino (ruleta europea, blackjack y baccarat), mercados de predicción de sí o no, cartera de criptomonedas a su precio real (CoinGecko), quinielas y liga fantasy.
- **Panel del creador de apuestas.** Alta de competiciones, equipos y eventos; resultados, suspensiones y anulaciones; límites de apuesta; riesgo de la casa por evento; cuentas de la casa y beneficio diario; anuncios internos; configuración del casino, las predicciones, las criptomonedas y las quinielas.
- **Para todos.** Avisos y correo al ganar, resumen semanal por correo, modo oscuro y accesibilidad (teclado, lector de pantalla, contraste y menos movimiento).

**Lo que no está:**
- HU-15 y HU-16 (cuenta bancaria y retiradas) y HU-38 a HU-43 (seguir usuarios, feed, privacidad y copiar apuestas) se descartaron (Won't).
- HU-107 tiene dos criterios sin hacer (CA-107.2 y CA-107.4): los bloqueos no se ven en la página del partido ni en el boleto, y su coste no se devuelve al empezar o suspenderse el partido.
- Las historias «integradas» están programadas y probadas, pero el Product Owner aún no las ha aceptado en una review.

## Cifras

Salen de [docs/requisitos/totales.md](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/requisitos/totales.md), que genera `python3 scripts/totales.py` y comprueba la CI. Si hay diferencia, vale ese archivo.

- **Historias de usuario:** 108 (116 números; 8 son huecos de historias descartadas): 46 hechas y 54 integradas en `main`. Hay 16 números descartados en total.
- **Criterios de aceptación:** 272.
- **Pruebas automáticas:** 794 en 127 clases.

La CI exige, además de las pruebas, una cobertura mínima (JaCoCo: 90 % de líneas y 75 % de ramas), el análisis estático (SpotBugs) y que las pruebas de mutación (PIT) detecten al menos el 80 % de los cambios. Qué prueba comprueba cada criterio está en la [matriz de trazabilidad](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/requisitos/trazabilidad.md).

## Cómo ejecutarla

Hace falta un **JDK 21**, por ejemplo [Eclipse Temurin 21](https://adoptium.net/). Maven va incluido como `mvnw`.

```bash
git clone --branch v1.0 https://github.com/riverri/Better-Web-de-Apuestas.git
cd Better-Web-de-Apuestas
./mvnw spring-boot:run        # en Windows: mvnw.cmd spring-boot:run
```

Abrir http://localhost:8080. En el primer arranque se crean dos usuarios de prueba:

| Rol | Email | Contraseña |
|---|---|---|
| Creador de apuestas (acceso a *Gestión*) | `creador@apuestas.es` | `creador123` |
| Usuario | `usuario@apuestas.es` | `usuario123` |

- Con `DEMO_DATOS=true ./mvnw spring-boot:run` se cargan además jugadores, apuestas y una liga de demostración.
- Las pruebas: `./mvnw test`. Lo mismo que hace la CI: `./mvnw verify`.
- Sin servidor de correo, los enlaces de verificación y de recuperar la contraseña se escriben en la consola.

El resto (túnel para jugar desde otros ordenadores, API de datos, correo y base de datos) está en el [README](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/README.md#cómo-ejecutarlo).

## Documentación

- **Memoria del proyecto:** [docs/memoria/memoria.md](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/memoria/memoria.md), adjunta también a esta release. Sus enlaces a otros documentos funcionan en el repositorio, no en el archivo suelto.
- **Wiki:** https://github.com/riverri/Better-Web-de-Apuestas/wiki. Se publica sola desde `docs/wiki`.
- **Despliegue:** la web se publica en Render, con la base de datos PostgreSQL en Neon, y se vuelve a publicar con cada cambio en `main`. Cómo montarlo está en [Publicarla en Internet](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/README.md#publicarla-en-internet-servidor-permanente-y-gratuito) y en la página [Ejecutar y desplegar](https://github.com/riverri/Better-Web-de-Apuestas/wiki/Ejecutar-y-desplegar) de la wiki.
- **Requisitos:** [historias de usuario](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/requisitos/historias-de-usuario.md), [requisitos no funcionales](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/requisitos/requisitos-no-funcionales.md) y [Product Backlog](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/product-backlog.md).
- **Proceso:** [cómo aplicamos Scrum](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/proceso.md), [actas de los sprints](https://github.com/riverri/Better-Web-de-Apuestas/tree/v1.0/docs/scrum/sprints) y [métricas](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/metricas.md).
- **Diseño:** [diagramas UML](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/diseno/uml.md) y [decisiones](https://github.com/riverri/Better-Web-de-Apuestas/tree/v1.0/docs/decisiones).

## Resumen por sprint

Cada tag `sprint-N` marca el último commit de `main` dentro de las fechas del sprint. Se crearon en la entrega final, no al cerrar cada sprint. Los puntos son los de [metricas.md](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/metricas.md#velocidad-por-sprint), donde una historia cuenta en el sprint en el que se programó, aunque entrara en `main` más tarde.

| Sprint | Fechas | Tag | Commit | Puntos | Qué se hizo |
|---|---|---|---|---:|---|
| [1](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/sprints/sprint-1.md) | 19/09 – 3/10 | [`sprint-1`](https://github.com/riverri/Better-Web-de-Apuestas/tree/sprint-1) | `10cf7c8` (02/10) | 214 | 44 historias en 12 iteraciones, el 1 y el 2 de octubre. El MVP quedó completo en la iteración 4 |
| [2](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/sprints/sprint-2.md) | 3/10 – 17/10 | [`sprint-2`](https://github.com/riverri/Better-Web-de-Apuestas/tree/sprint-2) | `383b2be` (16/10) | 5 | HU-17 (recuperar la contraseña). Además, sin puntos: 34 fallos corregidos, criterios de aceptación, prioridades, wiki y gestión de riesgos |
| [3](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/sprints/sprint-3.md) | 21/10 – 3/11 | [`sprint-3`](https://github.com/riverri/Better-Web-de-Apuestas/tree/sprint-3) | `5054a6b` (03/11) | 33 | HU-54 (nombres ofensivos) y HU-55 a HU-62 (movimientos, casino y anuncios), programadas en una rama. El objetivo fue entender el código que ya había: comentarlo, resumirlo y revisarlo |
| [4](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/sprints/sprint-4.md) | 4/11 – 17/11 | [`sprint-4`](https://github.com/riverri/Better-Web-de-Apuestas/tree/sprint-4) | `387b767` (17/11) | 90 | HU-63 a HU-73 (predicciones y cripto), HU-76 a HU-80 y HU-84 y el requisito no funcional RNF-01. En ramas: HU-74 (baccarat), HU-75 (cash-out) y HU-81 a HU-83 (liga fantasy) |
| [5](https://github.com/riverri/Better-Web-de-Apuestas/blob/v1.0/docs/scrum/sprints/sprint-5.md) | 18/11 – 1/12 | [`sprint-5`](https://github.com/riverri/Better-Web-de-Apuestas/tree/sprint-5) | `2cb6fc2` (30/11) | 79 | 24 historias: las 16 planificadas (HU-86 a HU-92, HU-94 a HU-101 y HU-114) y 8 adelantadas del Sprint 6. Entran en `main` las historias de los Sprints 3 y 4 que estaban en ramas |
| Cierre | 2/12 – 18/12 | `v1.0` | `main` final | — | Memoria, revisión de la documentación, protección de `main` y esta release |

Por eso los tags `sprint-3` y `sprint-4` no llevan el código del casino, los anuncios, el cash-out ni la liga fantasy (HU-56 a HU-62, HU-74, HU-75 y HU-81 a HU-83), que se programaron en ramas: aparece a partir de `sprint-5`. Al revés, `sprint-4` ya lleva las 11 historias del Sprint 5 que se fusionaron el 17/11, un día antes de empezarlo (HU-86 a HU-92, HU-94 a HU-96 y HU-114).

## Equipo

Carlos Jurado (Scrum Master), Carlos Martín-Salas, Jaime Martín, David Ortega y Jing Li. Product Owner: Gonzalo Rubén Méndez Pozo (profesor).
