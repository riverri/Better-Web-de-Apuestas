# Sprint 5 · 18/11 – 01/12

> Acta del sprint, que terminó el 01/12. Lo que sale del repositorio está apuntado. Quedan sin rellenar la capacidad del equipo, las dailies y los comentarios del Product Owner en la review: solo los puede poner el equipo. Esta página se publica sola en la wiki desde `docs/scrum/sprints/sprint-5.md`: para cambiarla, edita ese archivo.

## Sprint Planning (19/11):

- **Asistentes:** Carlos Jurado, Carlos Martín-Salas, Jaime Martín, David Ortega, Jing Li
- **Sprint Goal:** Terminar las ampliaciones y diseñar más para dar oportunidades a todos los miembros del equipo.
- **Capacidad del equipo (horas):**
- **Acciones de la retrospectiva anterior que se incluyen:** las tres del [Sprint 4](https://github.com/riverri/IS1/blob/main/docs/scrum/sprints/sprint-4.md): más conciencia del uso de la IA (que otro integrante revise lo que se sube), mejorar la comunicación y avisar de los cambios que se hacen en el repositorio.


Los objetivos principales de este Sprint es terminar con las HU de las ampliaciones anteriores (HU55 - HU62 y HU74 - HU84). Además vamos a desarrollar e implementar nuevas funcionalidades que se detallarán en el Sprint Backlog para dar la oportunidad a todos los miembros de participar equitativamente en el desarrollo del proyecto. Además se seguirá trabajando en las mejoras propuestas en anteriores Sprints, además de minimizar los riesgos detectados en la gestión de riesgos y el plan RSGR.  Por último, se realizarán "auditorías" al grupo que desarrolla la app de RENFE y al grupo del plan de estudios, al mismo tiempo que nos realizarán "auditorías" otros dos grupos. Toda la documentación relativa a estos dos procesos será añadida a una nueva carpeta de la carpeta principal docs.

**NOTA**: Aunque en un primer momento se planificaron 6 Sprints por temas de tiempo y exámenes es posible que este sea el último Sprint que se desarrolle, se confirmará este detalle en el Sprint Review.

## Sprint Backlog
> **Cómo se estimó:** en horas con IA por historia, sacadas de la estimación de cada ficha ([historias de usuario](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/requisitos/historias-de-usuario.md#estimación)), en lugar de horas por tarea como en los Sprints 3 y 4. Las historias que se adelantaron del Sprint 6 (HU-105 a HU-107 y HU-111 a HU-113) se estimaron después de integrarlas, el 30/11, y las depuraciones no se estimaron. Las horas reales solo se apuntaron en diez historias (HU-51, HU-75, HU-105 a HU-107, HU-111 a HU-113, HU-115 y HU-116) y en las cuatro tareas del final de la tabla, así que este sprint solo se puede comparar con lo estimado en esas filas. Ver la [reflexión sobre las estimaciones](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/scrum/metricas.md#reflexión-sobre-las-estimaciones).

| Historia o tarea | Horas reales | Horas estimadas |
|---|---|---|
| Seguimiento: HU-86 (equipos favoritos), HU-90 (alerta de cuota) y HU-91 (evolución de la cuota), fila 48 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 8,7h |
| HU-87: supercuota, fila 49 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 2,9h |
| HU-88: logros en el perfil, fila 50 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 4,8h |
| HU-89: reto 1 contra 1 en las ligas, fila 51 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 4,8h |
| HU-92: resumen semanal por correo, fila 52 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 2,9h |
| HU-114 (antes HU-93): exportar mis apuestas y movimientos en CSV, fila 53 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 1,9h |
| HU-94: modo oscuro, fila 54 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 1,9h |
| HU-95: beneficio diario de la casa, fila 55 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 2,9h |
| HU-96: estadísticas por competición, fila 56 ([#113](https://github.com/riverri/IS1/pull/113)) | — | 1,9h |
| Mejora del aspecto de la web: cabecera en una fila, saldo siempre visible en el móvil, página de apostar en dos columnas y el mismo ancho en toda la web ([#115](https://github.com/riverri/IS1/pull/115), [#116](https://github.com/riverri/IS1/pull/116)) | — | — |
| Accesibilidad: HU-97 a HU-101 (teclado, lector de pantalla, contraste y ampliar, no solo color y menos movimiento), fila 57 ([#120](https://github.com/riverri/IS1/pull/120)) | — | 14,4h |
| HU-51: Ligas Privadas. Se ha corregido y extendido las funcionalidades que abarcan esta HU | 2h | 5h |
| HU-75: Cobrar antes de tiempo (cash-out). Se ha hecho visible en la página web y se han ampliado las funcionalidades que cubren esta HU. | 1,5h | 5,5h |
| HU-105: Bloquear a un amigo en un partido o selección | 0,5h | 4h |
| HU-106: Bloquear a toda la liga en un partido o selección | 0,5h | 4h |
| HU-107: Aplicar y caducar los bloqueos de la liga | 1h | 5h |
| HU-111: Alternar entre mis ligas y la clasificación global | 2h | 2h |
| HU-112: Consultar la clasificación global de ligas públicas | 3h | 2h |
| HU-113: Cambiar la visibilidad de una liga | 2h | 3h |
| HU-115: Recordar este navegador | 1,5h | 2h |
| HU-116: Cambiar el correo de mi cuenta | 10h | 3h |
| Informe de cobertura con JaCoCo y 13 pruebas más de HU-86 a HU-96 y HU-114. Arreglos: aceptar un reto de un partido ya empezado no devolvía el importe, y una alerta o supercuota de un partido que no existe daba un error 500 ([#121](https://github.com/riverri/IS1/pull/121)) | — | — |
| Datos de demostración para Render (`DEMO_DATOS=true`): jugadores con apuestas, partidos próximos, una supercuota y una liga; la comprobación de accesibilidad de la CI los usa | — | — |
| Depuración: errores 500 con ids inexistentes y nombres raros, retos que no se recalculaban al corregir ni se devolvían al dejar la liga, supercuota desde el boleto, bloqueo de apuestas y quinielas a la vez, resultados a mano que pisaba la API y límite de intentos con la contraseña actual ([#123](https://github.com/riverri/IS1/pull/123)) | — | — |
| Segunda depuración: sincronización con la API (eventos anulados, traspasos, fechas puestas a mano), partidos aplazados, quiniela con todo anulado, apuestas a la vez que se anula el partido, supercuota por debajo de la normal, alertas, avisos de corrección, `/ping` sin base de datos y perfil `compartir` ([#124](https://github.com/riverri/IS1/pull/124)) | — | — |
| Tercera depuración: panel de quinielas del creador, avisos que no se veían, creador en páginas de jugador, alertas de aplazados, partidos de ejemplo en el pasado, tiempos de espera del correo, y una prueba aleatoria de que el dinero siempre cuadra ([#126](https://github.com/riverri/IS1/pull/126)) | — | — |
| Cuarta depuración: dobles clics en el casino y la fantasy, ligas con bloqueos que no se podían borrar, puntos de la fantasy con traspasos y jugadores borrados, puesto del perfil con empates, impresiones de anuncios y anuncios para visitantes ([revisión de fallos](https://github.com/riverri/IS1/wiki/Revisión-de-fallos#cuarta-depuración-21112026)) | — | — |
| Quinta depuración: cierre de jornada en la liga fantasy (ADR 0007), cobro anticipado con supercuota, subidas de importe en el juego responsable, partidos en juego con la fecha cambiada, límite de envíos, quinielas con anulados y cuentas eliminadas, plantillas de la API ([revisión de fallos](https://github.com/riverri/IS1/wiki/Revisión-de-fallos#quinta-depuración-21112026)) | — | — |
| Sexta depuración y optimización: robo de cuenta con el cambio de correo, despliegue sin `REMEMBER_ME_KEY`, navegadores que no se podían revocar, error 500 en las predicciones, búsqueda con tildes, cuentas eliminadas en predicciones y cripto; índices en PostgreSQL (portada de 1 s a 42 ms) ([revisión de fallos](https://github.com/riverri/IS1/wiki/Revisión-de-fallos#sexta-depuración-y-optimización-23112026)) | — | — |
| Séptima, octava y novena depuración y segunda optimización: interbloqueo al apostar, anular predicciones sin crear dinero, dobles clics con error 500, la fantasy sin enlace, botones invisibles; caché del ranking y de la fantasy (de 3,8 s a 159 ms) ([revisión de fallos](https://github.com/riverri/IS1/wiki/Revisión-de-fallos#séptima-octava-y-novena-depuración-y-segunda-optimización-23112026)) | — | — |
| Revisión del código de otros en `main` (David Ortega): cash-out y bloqueos de liga del PR #128. Encontró que con el cash-out se ganaba dinero de forma repetible, lo demostró con una prueba y abrió los issues [#134](https://github.com/riverri/IS1/issues/134) a [#137](https://github.com/riverri/IS1/issues/137) | 1,5h | 5,5h |
| Arreglo del cash-out: el jugador ya no puede mover su propia oferta con otras apuestas suyas, con dos pruebas que fallan sin el arreglo (David Ortega, [#138](https://github.com/riverri/IS1/pull/138)) | 1h | 1,4h |
| Incidencia I-01 (PR fusionados en desorden el 21/11): análisis, retrospectiva y reglas en la wiki (David Ortega, [#141](https://github.com/riverri/IS1/pull/141)) | 1h | 1,5h |
| RTF al Planificador de Estudios (grupo 6): revisión del repositorio, informe, reunión del 30/11 y acta (David Ortega y Jaime Martín, [#179](https://github.com/riverri/IS1/pull/179)) | 5h | 6h |
| **Total** | **24h** (solo las diez historias con horas apuntadas) | **82,6h** (solo las historias: 47,1h de las 16 planificadas y 35,5h de las diez añadidas) |

Las horas estimadas son las «horas con IA» de cada historia en [historias-de-usuario.md](../../requisitos/historias-de-usuario.md). Las horas reales solo se apuntaron en diez historias (HU-51, HU-75, HU-105 a HU-107, HU-111 a HU-113, HU-115 y HU-116) y en las tareas de revisión del final de la tabla; en las demás no se apuntaron durante el sprint y se quedan como no registradas («—»). Las depuraciones y mejoras no se estimaron antes de hacerlas.

**Hecho en el sprint:** las dieciséis historias (HU-86 a HU-92, HU-94 a HU-101 y HU-114) están integradas en `main`, con sus 41 criterios de aceptación cubiertos por pruebas automáticas ([trazabilidad](https://github.com/riverri/IS1/blob/main/docs/requisitos/trazabilidad.md)). La fusión de las historias propuestas con `historias-de-usuario.md`, que el acta del Sprint 4 dejaba para este sprint, también está hecha ([#107](https://github.com/riverri/IS1/pull/107)).

## Sprint Review (28/11)
- **Historias completadas:** En este Sprint se realizaron 24 HU (79 puntos), que son más que las 16 HU planificadas porque se adelantaron 8 del Sprint 6 (HU-105 a HU-107, HU-111 a HU-113, HU-115 y HU-116). Además entraron en `main` 13 HU que se programaron en ramas en sprints anteriores y cuentan en ellos: 8 del Sprint 3 (HU-55 a HU-62) y 5 del Sprint 4 (HU-74, HU-75 y HU-81 a HU-83). Antes se contaban 30; HU-102 a HU-104 y HU-108 a HU-110 se descartaron el 07/12 por duplicadas
- **Historias no completadas (vuelven al Product Backlog):** Ninguna se han realizado todas las HU propuestas para el proyecto
- **Horas reales frente a estimadas:** solo se pueden comparar en parte. Las 16 historias planificadas sumaban 47,1 h estimadas (ver el Sprint Backlog), pero sus horas reales no se apuntaron durante el sprint. En las diez historias que sí las tienen se emplearon 24 h frente a 35,5 h estimadas.

Como ya ha sido mencionado en el Sprint Planning el equipo contaba con un Sprint más para terminar el proyecto, por ello cuando fuimos notificados de que este sería el último Sprint se decidió desarrollar todas las HU que estaban planificadas para estos dos últimos Sprints (Sabemos que en SCRUM se planifica Sprint a Sprint, pero como eran los dos últimos, todo lo que no se había planificado para este Sprint se había dejado para el siguiente o descartado ) para dejar terminado y cerrado el proyecto y para dar la oportunidad de participar a aquellos miembros que habían realizado menos tareas durante los Sprints precedentes. Por todo ello, somos conscientes de que este Sprint conllevó una carga de trabajo descompensada con los realizados con anterioridad.

## Sprint Retrospective (28/11)

### Seguimiento de las acciones del Sprint 4
| Acción | ¿Se cumplió? |
|---|---|
| Notificar de los cambios al resto del grupo | Sí, gracias al grafo en línea, a la creación de issues y a las actualizaciones vía mensajes de texto se cree que el equipo ha logrado tener una buena comunicación y noción de lo que ocurría en el proyecto |
| Consciencia del uso de la IA | No se ha llegado a tener una idea precisa de las tareas realizadas por la IA sin embargo se ha reducido el número de commits realizados por la IA sin revisión humana y se ha procurado que todos los nuevos cambios hayan sido confirmados por un humano aunque eso no corrige el problema general |

### Seguimiento de riesgos
| Riesgo | Cambio | Por qué | Acción |
|---|---|---|---|
| R08 · Conflictos al integrar cambios | Se materializó | El 21/11 se fusionaron cinco PR en un orden distinto del previsto: el baccarat no llegó a `main` y su migración quedó detrás de otra ya aplicada (ver abajo, I-01 en [Revisión de fallos](../../wiki/Revisión-de-fallos.md#al-integrar)) | Un PR cada vez, sin PR apilados, y el número de migración se revisa justo antes de fusionar |

**Nota:** El resto de cambios en los riesgos y sus variaciones fueron anotados en la nueva versión de la gestión de riesgos como fue sugerido por los grupos que nos realizaron las pertinentes RTF, este riesgo se deja anotado aquí pues es especialmente relevante para el desarrollo del proyecto pues refleja un riesgo que se hizo real. Este se detallará en la siguiente sección

### Qué fue bien y qué mejorar (Desorden de los Pull Requests)

**Mejorar: PR fusionados en desorden (21/11).** Quedaban cinco PR de código listos: el arreglo del cash-out (#138), la liga fantasy (#133, migración V27), la vuelta del casino (#125), el baccarat (#132, migración V26) y los anuncios y movimientos (#131). El orden previsto era casino → baccarat → fantasy, pero se fusionaron en otro orden debido a un despiste por parte de uno de los miembros:

1. **Migraciones fuera de orden.** La fantasy (V27) entró antes que el baccarat (V26). Flyway no aplica una migración con número menor que la última que ya tiene la base de datos, así que al fusionar el baccarat la base de datos de Render no habría arrancado.
2. **PR apilado fusionado en la rama equivocada.** El baccarat se hizo encima de la rama del casino porque lo necesita, así que su PR apuntaba a `codigo/vuelve-casino` y no a `main`. Se fusionó 21 segundos después que el casino, antes de que GitHub cambiara su base a `main`. El baccarat acabó en la rama del casino, que ya estaba fusionada, y `main` se quedó sin él, aunque GitHub mostraba el PR como fusionado.

Además, los PR del casino y de los anuncios añadían una tarjeta en el mismo hueco del panel de gestión: el segundo en fusionarse habría dado conflicto.

**Cómo se solucionó:** la migración del baccarat se renumeró a V28. Se abrió un PR nuevo, ya contra `main` (#140). La tarjeta de anuncios se movió de sitio en #131. Antes de fusionar, se probó en local `main` con los PR que quedaban juntos: 584 pruebas en verde. Después se fusionaron de uno en uno, esperando al CI de cada uno, y se comprobó que `main` quedaba idéntico a lo probado. No se llegó a romper Render: el fallo se vio antes de que el baccarat entrara en `main`.

**Qué fue bien:** el CI y las pruebas permitieron comprobar la combinación antes de fusionarla. El fallo quedó en ramas y no llegó a producción.

### Acciones de mejora para un hipotético Sprint 6
| Acción | Responsable | Cómo se comprueba |
|---|---|---|
| Fusionar los PR de uno en uno: el siguiente solo cuando el CI de `main` del anterior esté en verde | Quien fusiona | Historial de `main` y de Actions |
| No fusionar PR apilados: cuando entra su base, se cambia su destino a `main` (o se abre otro) y se espera a que el CI vuelva a pasar | Autor del PR | La base del PR es `main` al fusionarlo |
| Comprobar el número de la migración justo antes de fusionar: tiene que ser mayor que la última de `main` | Autor del PR | `ls src/main/resources/db/migration/h2` frente a la rama |
