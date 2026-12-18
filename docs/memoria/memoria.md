# Memoria del proyecto Better

> **Versión del 16/12/2026**, para la entrega del 18/12. Junta en un solo documento lo que piden las instrucciones de la entrega final ([#186](https://github.com/riverri/Better-Web-de-Apuestas/issues/186)), enlazando lo que ya hay en `docs/` y en la wiki. Cada apartado sale del repositorio y de GitHub. Recuento del 14/12/2026 en `main` (`e739754`): [108 historias, 272 criterios y 794 pruebas JUnit en 127 clases](../requisitos/totales.md). Sigue valiendo el 16/12: desde ese commit no han cambiado el código, las pruebas ni las historias. El apartado 4.6 indica la fecha de cada ejecución y medición de cobertura. Las cifras de issues y pull requests son las de GitHub el 16/12, hasta el PR #227.
>
> **Lo que queda por completar** solo lo sabe el equipo y está marcado en su sitio:
> - ejemplos de diálogos con la IA de Jing Li y de Carlos (5.4, [#187](https://github.com/riverri/Better-Web-de-Apuestas/issues/187)) y cómo escribían los prompts Jing Li y Carlos Jurado (5.3);
> - la revisión de su apartado por Jaime Martín (6.2) y Jing Li (6.4) ([#188](https://github.com/riverri/Better-Web-de-Apuestas/issues/188));
> - las horas y el reparto del trabajo en la RTF de Renfe (3.1, [#195](https://github.com/riverri/Better-Web-de-Apuestas/issues/195));
> - la release y las etiquetas de los sprints (2.8, [#189](https://github.com/riverri/Better-Web-de-Apuestas/issues/189));
> - comprobar con las instrucciones los puntos 2.3 y 2.4, que aquí no tienen apartado propio (ver la nota bajo el índice).
>
> Las horas reales que no se apuntaron (Sprints 1 a 3 y las 16 historias planificadas del Sprint 5) no se pueden recuperar y así se dice en 2.5.

## Introducción

**Better** es una web de apuestas deportivas que propone otra forma distinta de entender el concepto de apuestas. Al contrario que otras plataformas convencionales, lo que propone Better es una experiencia **meramente recreativa**, sin el riesgo de las pérdidas. Para ello, se utiliza un **sistema interno de monedas**, las cuales no van más allá de la web, y son a la vez moneda de cambio para apostar y puntuación del usuario para la **clasificación** tanto general como la de sus amigos.

Ofrece distintas opciones en el **ámbito deportivo**, como fútbol, baloncesto o incluso Fórmula 1; y dentro de cada categoría incluye **diversidad de apuestas**, como la clásica 1x2 de resultado, pero también, en el fútbol, doble oportunidad, número de goles o si marcan los dos equipos. Todas ellas pueden agruparse en las conocidas como **combinadas** para aumentar más aún las ganancias potenciales, e incluso cobrarse antes de que empiecen los partidos gracias a la opción de **cash-out**. Las cuotas las calcula un **algoritmo propio** a partir de la calidad y la forma de cada equipo.

Además de todo ello, la aplicación ofrece **funcionalidades muy innovadoras**, como **mercados de predicción**, en los que se puede participar por medio de la compra de **acciones** a favor o en contra **de sucesos específicos** en función de cómo de posible es que ocurran. También se le da al usuario acceso a una **cartera de criptomonedas**, para poder operar con ellas con **precios reales** que se actualizan cada cierto tiempo; e incluso está la opción de participar en una **Liga Fantasy** con tus amigos, contra los que compites **dirigiendo tu equipo ficticio**. Completan la oferta las **quinielas** y un **casino** con ruleta, blackjack y baccarat.

Está hecha con **Spring Boot**, un *framework de Java* que ayuda con la creación de Aplicaciones Web, APIs y Microservicios; y **Thymeleaf**, un *motor de plantillas* que, a partir del servidor, es capaz de generar vistas HTML5 dinámicas con los datos de nuestra aplicación.

**Better** está publicada en **Render**, un proveedor o *host de páginas web*, que nos proporciona la *URL*; los datos se guardan en una base de datos PostgreSQL en **Neon**. Toda la **documentación** relativa a la aplicación web está en la **wiki** (https://github.com/riverri/Better-Web-de-Apuestas/wiki).

## Índice

- [2.1 Organización del equipo](#21-organización-del-equipo-y-cómo-evolucionó)
- [2.2 Historias de usuario](#22-historias-de-usuario)
- [2.5 Estimación](#25-estimación-y-cómo-se-refinó)
- [2.6 Evolución del Product Backlog](#26-evolución-del-product-backlog)
- [2.7 Del Product Backlog a cada Sprint Planning](#27-del-product-backlog-a-cada-sprint-planning)
- [2.8 Uso de GitHub](#28-uso-de-github)
- [3. Otras tareas de gestión: RTF y riesgos](#3-otras-tareas-de-gestión-revisiones-técnicas-formales-y-riesgos)
- [4. Estrategia de pruebas](#4-estrategia-de-pruebas)
- [5. Uso de IA generativa](#5-uso-de-ia-generativa)
- [6. Trabajo de cada miembro](#6-trabajo-de-cada-miembro)

Este documento no tiene apartados 2.3 ni 2.4: pasa del 2.2 al 2.5 desde el primer borrador (#207). Lo que no tiene apartado propio y se enlaza desde aquí son las actas de cada sprint (Planning, Daily, Review y Retrospective), en [`docs/scrum/sprints/`](../scrum/sprints/), y las métricas y la reflexión sobre las estimaciones, en [metricas.md](../scrum/metricas.md).

## 2.1 Organización del equipo y cómo evolucionó

**Roles** ([proceso.md](../scrum/proceso.md#roles)):

| Rol | Quién |
|---|---|
| Product Owner | El profesor. Ordena el Product Backlog y acepta en las reviews lo que está terminado |
| Scrum Master | Carlos Jurado ([#28](https://github.com/riverri/Better-Web-de-Apuestas/issues/28)) |
| Equipo de desarrollo | Los cinco miembros: Carlos Jurado, Carlos Martín-Salas, David Ortega, Jaime Martín y Jing Li |

Sprints de dos semanas, del 19/09 al 01/12: cinco en total, aunque se planificaron seis. Las actas están en [`docs/scrum/sprints/`](../scrum/sprints/) y se publican solas en la wiki.

**Cómo cambió la forma de trabajar:**

| Sprint | Cómo trabajamos | Qué cambió y por qué |
|---|---|---|
| 1 (19/09 – 3/10) | Una sola persona programó el MVP con IA en dos días, en 12 iteraciones ([sprint-1.md](../scrum/sprints/sprint-1.md)) | Fue el punto de partida: mucho código y poco proceso. Las retrospectivas de las iteraciones se escribieron después ([#29](https://github.com/riverri/Better-Web-de-Apuestas/issues/29)) |
| 2 (3/10 – 17/10) | Todo el equipo revisó lo hecho: 34 fallos corregidos, criterios de aceptación, prioridades, wiki y gestión de riesgos | En la presentación de clase, el profesor nos dijo que faltaban estimaciones y prioridades. Lo pusimos como objetivo del sprint |
| 3 (21/10 – 3/11) | Objetivo: que cada miembro supiera explicar un paquete del código. Primer sprint planificado en horas | Replanteamos la metodología: el ritmo del Sprint 1 solo era posible con IA y no seguía Scrum ([sprint-3.md](../scrum/sprints/sprint-3.md)) |
| 4 (4/11 – 17/11) | Sprint Backlog en el [grafo del equipo](https://grafo-better.vercel.app) ([decisión 0003](../decisiones/0003-seguimiento-en-el-grafo.md)). Revisión de cada PR por otro miembro. Primeras horas reales (35,3 h frente a 32 h estimadas) | El tablero de GitHub Projects no enseñaba las dependencias ni la carga de cada persona |
| 5 (18/11 – 1/12) | Historias nuevas para que todos participaran. Revisiones técnicas formales con otros grupos y una interna | La retrospectiva del Sprint 4 vio que el trabajo lo hacían dos o tres personas |
| Cierre (2/12 – 18/12) | Protección de `main` (desde el 07/12, ningún cambio entra sin PR aprobado y CI en verde). Issues de la entrega final y milestones por sprint | 14 commits directos a `main` entre el 30/11 y el 07/12 y la revisión del repositorio frente a la teoría |

**Herramientas de coordinación:**
- **Chat del grupo:** las dailies, los días que había trabajo en el proyecto ([nota sobre el Daily](../scrum/proceso.md#eventos)), y los avisos de cambios; actuó como sustituto a los Daily Scrums.
- **Grafo del equipo** (desde el Sprint 4): tareas, dependencias, responsable y estado.
- **GitHub:** issues, pull requests, milestones y la wiki (apartado 2.8).

**Qué aprendimos:**
- Un sprint hecho por una sola persona con IA da mucho producto, pero deja al resto del equipo sin conocerlo. Lo pagamos en los Sprints 2 y 3, dedicados casi enteros a entenderlo y arreglarlo.
- Las normas que no impone la herramienta no se cumplen siempre: la revisión de cada PR estaba acordada desde el Sprint 3, pero no se hizo obligatoria hasta proteger `main`.
- **El reparto de tareas solo quedó escrito una vez.** El planning del Sprint 3 es el único con un responsable por tarea ([sprint-3.md](../scrum/sprints/sprint-3.md)). En los Sprints 4 y 5, el Sprint Backlog del acta no dice quién hace cada fila (salvo las cuatro últimas del Sprint 5): el responsable se llevaba en el grafo. Quién programó cada historia está en el apartado 6.
- **En la comunicación funcionó el chat, no la reunión.** Las dailies presenciales se dejaron porque no siempre podían ir todos (review del Sprint 3 y retrospectiva del Sprint 4). Funcionó contar los cambios por el chat del grupo y llevar las tareas en el grafo. Aun así, la retrospectiva del Sprint 4 pide avisar de todos los cambios, porque no todos lo hacían. La del Sprint 5 da esa acción por cumplida.
- A partir del feedback recibido sobre los métodos ágiles, pudimos darnos cuenta que no estábamos aplicando scrum correctamente y fuimos capaz de corregirlo en los sprints posteriores.

## 2.2 Historias de usuario

Todas están en [historias-de-usuario.md](../requisitos/historias-de-usuario.md). Cada ficha tiene:
- el formato *Como… quiero… para…*;
- la fila del Product Backlog, la prioridad (1 a 5) y el sprint;
- el estado y la estimación: puntos, líneas, horas sin IA y con IA, y coste de la IA;
- los criterios de aceptación *Dado / Cuando / Entonces*, con identificador CA-xx.y.

Las cifras salen de [totales.md](../requisitos/totales.md), que genera `scripts/totales.py`. La CI comprueba en cada PR que están al día.

**Cómo se comprueba su calidad:**
- **INVEST:** historia por historia, en [invest.md](../requisitos/invest.md).
- **Trazabilidad:** cada criterio enlazado con la prueba que lo comprueba, en [trazabilidad.md](../requisitos/trazabilidad.md). La CI falla si una prueba citada no existe.
- **Lo que no es una historia de usuario** va aparte. El tiempo de carga es el requisito no funcional [RNF-01](../requisitos/requisitos-no-funcionales.md).

**Correcciones que salieron de las revisiones:**

| Qué se encontró | Qué se hizo |
|---|---|
| HU-85 y HU-93 no eran historias de usuario (RTF del 27/11) | Se descartaron y se dejó su hueco. HU-85 pasó a ser RNF-01 y la antigua HU-93, HU-114 |
| HU-102 a HU-104 repetían HU-75, y HU-108 a HU-110 repetían HU-51 (RTF de GoodReads) | Se descartaron como duplicadas, y lo nuevo de HU-103 y HU-104 pasó a HU-75 (#206) |
| Puntos fuera de la escala de Fibonacci: HU-03, HU-05 y HU-10 | Corregidos a 13, 5 y 5 |
| Cifras distintas entre documentos y estados desfasados ([#198](https://github.com/riverri/Better-Web-de-Apuestas/issues/198)) | Un solo origen para las cifras (`totales.py`) y estados revisados contra el código |
| Prioridad 1–5 que no cuadraba con el MoSCoW de su fila: HU-26, HU-27, HU-32, HU-36, HU-46 y HU-49 (#198) | Se ajustan a la regla del documento (M → 1–2, S → 2–3, C → 3–4, W → 5). Si el Product Owner prefiere otro orden, lo que cambia es el MoSCoW de la fila |

**Qué aprendimos:** escribir las historias después de programarlas, como pasó en el Sprint 1, hace que los criterios describan lo que ya hay en vez de lo que se pide. Desde el Sprint 4, las historias de la ampliación se escribieron antes de programarlas, y aun así dos grupos de ellas acabaron duplicando otras.

## 2.5 Estimación y cómo se refinó

La tabla completa, sprint a sprint, está en [proceso.md](../scrum/proceso.md#cómo-cambió-la-forma-de-estimar). La reflexión sobre lo que hicimos mal y lo que haríamos desde el principio está en [métricas](../scrum/metricas.md#reflexión-sobre-las-estimaciones). Cada acta de sprint empieza su planning con un recuadro «Cómo se estimó» ([#192](https://github.com/riverri/Better-Web-de-Apuestas/issues/192)).

| Sprint | Unidad y método | Comparación con lo real |
|---|---|---|
| 1 | Puntos de historia por iteración, puestos al planificar cada iteración y no el sprint | No. La velocidad (214 puntos en dos días con IA) no sirve para planificar |
| 2 | Estimar fue el propio objetivo: prioridades el 16/10 y modelo de horas y coste de la IA el 20/10 | No |
| 3 | Horas por tarea (20 h) | No se apuntaron las horas reales |
| 4 | Horas por tarea (32 h) | Sí: 35,3 h reales. El total se acerca, pero las filas fallan mucho |
| 5 | Horas con IA por historia, de su ficha (47,1 h de las 16 planificadas) | Solo en parte. Las 16 planificadas no tienen horas reales. Sí las tienen las diez historias que se añadieron al acta después (#226): 24 h reales frente a 35,5 h estimadas |

**El modelo de estimación** ([historias de usuario, «Estimación»](../requisitos/historias-de-usuario.md#estimación)):
- puntos de Fibonacci y líneas de código (82 líneas por punto)
- horas sin IA con tres valores (PERT) y COCOMO para comprobar
- horas con IA repartidas en dirigir a la IA, revisar el código, comprobar los criterios y corregir fallos
- coste de la IA en dólares.

**Qué refinamos:** pasamos de puntos puestos después a horas antes de empezar, y separamos el tiempo de revisar, que es lo que más pesa cuando el código lo escribe la IA. Lo que no llegamos a hacer bien es apuntar siempre las horas reales, así que solo el Sprint 4 tiene la comparación completa. El Sprint 5 la tiene para diez historias ([sprint-5.md](../scrum/sprints/sprint-5.md)).

## 2.6 Evolución del Product Backlog

### Cómo se mantuvo el backlog

El Product Backlog está en `docs/scrum/product-backlog.md`. Es una tabla con una fila por elemento: orden, descripción, estimación, puntos, valor, MoSCoW, si es del MVP y estado. Cada historia de usuario, con sus criterios de aceptación, está en `docs/requisitos/historias-de-usuario.md`. Cada historia remite a su fila.

- **Quién lo ordena.** Según `docs/scrum/proceso.md`, el Product Owner es el profesor. Él decide el orden y acepta en las reviews lo que está terminado. En la práctica, el equipo escribió las filas nuevas y las añadió siempre al final. El orden de las 27 filas iniciales no ha cambiado y ninguna fila se ha renumerado. El acta del Sprint 4 reconoce que la ampliación se escribió sin consultar antes al Product Owner (riesgo R16).
- **Cómo se prioriza.** Hay dos niveles:
  - **MoSCoW por fila** (Must, Should, Could, Won't). Viene del backlog inicial. El MVP son las filas Must.
  - **Prioridad del 1 (muy alta) al 5 (muy baja) por historia**. Se añadió del 16/10 al 19/10. Desde el 06/11 tiene que ser coherente con el MoSCoW de su fila: M → 1–2, S → 2–3, C → 3–4, W → 5.
- **Cómo se registran los cambios.** Cada cambio entra por un pull request o por un commit en `main`. No hay un registro aparte. La tabla de abajo sale del historial de Git de `product-backlog.md`, `historias-de-usuario.md` y `historias-ampliacion-propuestas.md` (este último existió del 03/11 al 16/11), y de las actas de `docs/scrum/sprints/`.
- **Huecos en la numeración.** Una historia descartada conserva su número (queda como hueco) para no renumerar las demás.

### Historial de cambios

Fechas de fusión en `main`. Cuando un cambio se hizo en una rama y entró en `main` más tarde, se indican las dos fechas.

| Fecha | Cambio | Por qué | Dónde se ve (commit/PR) |
|---|---|---|---|
| 01/10 | **Backlog inicial:** 27 filas copiadas del PDF del equipo (`Product_Backlog_IS1.pdf`), con MVP (filas 1–12 y 15–18), valor, estimación en fracciones de sprint y MoSCoW. 43 historias (HU-01 a HU-43). Las filas 25 (cuenta bancaria: HU-15 y HU-16) y 26 (parte social: HU-38 a HU-43) ya figuran como **W**. | Punto de partida del Sprint 1 (19/09–03/10). El MoSCoW llegó como propuesta «a validar por el equipo», y en el mismo PR se quitó esa nota. | #2 (`e2c8c12`, `1226e46`) |
| 01/10–02/10 | **Filas 28 a 35:** apuestas a largo plazo (28; HU-44 y HU-45), editar eventos, cambiar nombre y perfil público (29–31; HU-46 a HU-48), plantillas (32; HU-49 y HU-50), ligas privadas, más tipos de apuesta y cuentas de la casa (33–35; HU-51, HU-52 y la que entonces era HU-54). Se llega a 35 filas y 53 historias. | No consta en los PR. Todas se hicieron dentro del Sprint 1 (iteraciones 6 a 11). | #11, #17, #21, #22 |
| 02/10 | Columna **Estado**. Las filas 25 y 26 pasan a «No se hará» (**Won't**): HU-15, HU-16 y HU-38 a HU-43. | La fila 25 chocaba con la idea de «sin dinero real» de la propuesta. De la parte social solo se hace el perfil público (fila 31). | #22 (`064336b`) |
| 06/10 | Criterios de aceptación de todas las historias, numerados (CA-xx.y) y en formato Dado / Cuando / Entonces. Las Won't figuran como «Descartada (Won't)». | Revisión del Sprint 2. | #70 (`cbbb1cc`) |
| 16/10–19/10 | **Prioridad del 1 al 5** en cada historia (Carlos Jurado, commits directos a `main`). | Objetivo del Sprint 2: completar las historias con prioridades y estimaciones, «lo que nos comentó el profe en la presentación» (acta del Sprint 2). | `2c0c207`, `383b2be`, `1ab267e` |
| 20/10 | **Estimación de cada historia:** puntos, líneas de código, horas sin IA y con IA, y coste de la IA. | El mismo objetivo del Sprint 2. | #82, #83 |
| 22/10 | La columna Estado deja de hablar de «Sprint 1 a 12»: pasan a ser iteraciones del Sprint 1. | Ajustar los sprints al calendario real. | #84 (`2f29c43`) |
| 23/10–24/10 | **David Ortega escribe HU-55 a HU-73** (19 historias; filas 36 a 40: movimientos del saldo, anuncios, casino, mercados de predicción y criptomonedas), con su código, en ramas propias. No entran en `main`. | Ampliación hecha fuera de la planificación del Sprint 3 (acta del Sprint 3). | PR #86 a #90 (`e241be0` a `7f75e2b`) |
| 26/10 | «Cuentas de la casa» pasa de HU-54 a **HU-53** (en el resumen del 06/10 no había ninguna HU-53). Se ajustan varias prioridades, y otra vez el 01/11. | Renumeración del equipo (así la cita #99). La razón de cada prioridad no consta. | `dae1fbd`, `dd85aec`, `4db9b6e` |
| 03/11 | Archivo aparte `historias-ampliacion-propuestas.md` con HU-55 a HU-73, marcadas como propuesta pendiente de aprobar por el Product Owner. | No tocar el backlog aprobado ni generar conflictos. La numeración coincidía con la discusión #74. | #97 |
| 05/11–06/11 | **HU-74 a HU-84 diseñadas en el Sprint 4** (baccarat, cash-out, riesgo de la casa, correo, quiniela, fantasy y ranking por juego). Se acuerdan en la planning del 05/11 y se escriben el 06/11 en el archivo de propuestas. El mismo commit añade la regla prioridad ↔ MoSCoW y la columna Puntos. | Sprint Goal del Sprint 4: dejar la ampliación escrita para que el Product Owner decida qué entra. | `d177ad8` |
| 06/11 | **HU-55 a HU-73 entran en `main`** con su código: se pasan a `historias-de-usuario.md` y a las filas 36 a 40, con el estado «Integrada (06/11)». | David decidió integrarlas sin esperar a la aprobación del Product Owner ni a otra revisión. El acta del Sprint 4 lo registra y sube los riesgos R04 y R16. | #99 |
| 06/11 | **Salen de `main` HU-55 y HU-60 a HU-62** (página de movimientos y anuncios): se quita el código y las historias pasan a «Pendiente de subir». | «Se quitan de main para subirlos más adelante» (#100). | #100 (`fb86dba`) |
| 06/11 | **HU-54 nueva:** filtro de nombres ofensivos. Ya estaba hecha desde el Sprint 3 (issue #75, PR #84, 22/10), pero no tenía ficha. Todavía no tiene fila. | Era la única historia del Sprint 3 (acta del Sprint 3). | `78770b7` |
| 13/11 | **Sale de `main` el casino (HU-56 a HU-59).** Las fichas no cambian hasta el 16/11, cuando pasan a «Pendiente de subir» (#107). | «Para subirlo más adelante» (#101). | #101 |
| 15/11 | **HU-85** (tiempo de carga mínimo y keep-alive en Render) y **fila 41**. | Render apaga la web gratuita tras 15 minutos sin visitas. | #102 |
| 16/11 | **HU-74 a HU-84 pasan a `historias-de-usuario.md`** y se borra el archivo de propuestas. **Filas 42 a 47** nuevas (el baccarat va en la 37). HU-76 a HU-80 y HU-84 ya están integradas (#106). Quedan 85 historias. | El acta del Sprint 4 dejaba la fusión para el Sprint 5; se adelantó. | #106, #107 |
| 16/11–17/11 | **HU-75 y HU-86 a HU-96** entran con su código y las filas 48 a 56 (#108). Al día siguiente se quitan (#112, revert de #108). Ese mismo día vuelven HU-86 a HU-96 como historias del Sprint 5 (#113). HU-75 se queda por hacer. | No consta en #112. #113 dice que no cuentan en la review del Sprint 4. | #108, #112, #113 |
| 18/11–19/11 | **HU-97 a HU-101** (accesibilidad WCAG 2.1 AA) y **fila 57**. | Sprint 5. | #119, #120 |
| 20/11 | **HU-102 a HU-110** (cash-out de combinadas, bloqueos entre amigos de una liga y clasificación de una liga), de Carlos Martín-Salas, y **HU-111 a HU-113** (ligas públicas). No tienen fila propia. | Sprint Goal del Sprint 5: diseñar más historias para que participe todo el equipo. | #128, `665c32e` |
| 20/11–21/11 | **La antigua HU-93 (exportar a CSV) pasa a HU-114.** El número HU-93 se reutiliza para «Publicidad de Better» (Jaime Martín). El 21/11 se cambia el número también en el código y las pruebas. | El texto del commit no da la razón. Reutilizar el número obligó a cambiarlo en todo el repositorio (#130). | `b2ad61a`, #130 |
| 21/11 | **Vuelven a `main`** el casino (HU-56 a HU-59, #125) y la página de movimientos y los anuncios (HU-55 y HU-60 a HU-62, #131). También entran el baccarat (HU-74, #140) y la fantasy (HU-81 a HU-83, #133). Las fichas pasan a «Integrada» el 22/11 (#163). | Son el revert de #101 y de #100. | #125, #131, #133, #140, #163 |
| 21/11 | La nueva HU-93 recibe la **fila 58**. HU-75 (cash-out) pasa a «Integrada», porque ya estaba en `main` desde #128 y #153. | Issue #137. | #155 |
| 22/11 | Estados comprobados contra el código. HU-108 a HU-110 se dejan como propuestas. | «Casi todo lo que piden ya lo da el ranking de cada liga (HU-51)» (#163). | #163 |
| 27/11 | **HU-85 y HU-93 descartadas.** Quedan como huecos. HU-85 pasa a ser el requisito no funcional **RNF-01**, que sigue en la fila 41. Se descarta la fila 58. | No eran historias de usuario. HU-85 dice cómo debe comportarse el sistema, no lo que hace un actor. HU-93 la pedía el Product Owner y no un actor de la web, el banner queda fuera del sistema y lo de dentro ya lo cubren HU-60 a HU-62. | #171, #172 |
| 27/11 | **Fila 59 para HU-54.** HU-102 a HU-113 figuran como ampliación de las filas 33 y 42. Puntos fuera de la escala de Fibonacci corregidos (HU-03 a 13, HU-05 a 5, HU-10 a 5). Las Won't conservan sus puntos, pero no tienen líneas, horas ni coste. | Compromisos de la revisión técnica formal (RTF) del 27/11. | #173 |
| 27/11 | **HU-115 y HU-116** (recordar el navegador, cambiar el correo) y **fila 60**. Ya estaban integradas desde el 22/11, pero sin historia. `scripts/totales.py` genera `totales.md` y la CI comprueba que está al día. | Revisión técnica interna: funciones sin historia (B-09) y totales que no cuadraban entre documentos (B-07). | #174 |
| 30/11 | **HU-102 a HU-113 estimadas.** HU-108 a HU-110 pasan de «Propuesta» a «Integrada (Sprint 5)». | La estimación era un compromiso de la RTF del 27/11. El cambio de estado de HU-108 a HU-110 no se explica en el PR. | #178 (Carlos Martín-Salas) |
| 07/12 | **HU-102 a HU-104 se descartan dentro de HU-75** (lo que añadían pasa a CA-75.5 a CA-75.7) y **HU-108 a HU-110 dentro de HU-51**. | Estaban duplicadas (RTF del grupo GoodReads, punto 1.4). | Se fusionó en #203, se revirtió ese mismo día en #205 porque había entrado sin revisión, y se volvió a proponer en #206, que se integró el 08/12 con la aprobación de otro miembro |

Las historias Won't (HU-15, HU-16 y HU-38 a HU-43) siguen descartadas desde el 02/10. Después solo cambiaron dos cosas. Su prioridad, que el 16/10–19/10 iba del 3 al 5 y desde el 06/11 es 5 en todas, por la regla W → 5 (`d177ad8`). Y cómo se cuentan, desde el 27/11 (#173).

### Cifras en cada momento

| Fecha | Filas del backlog | Historias | Dónde |
|---|---:|---:|---|
| 01/10 | 27 | 43 | #2 |
| 02/10 | 35 | 53 | #22 |
| 06/11 | 40 | 72 (más 11 propuestas en un archivo aparte) | #99 |
| 16/11 | 47 | 85 | #107 |
| 17/11 | 56 | 96 | #113 |
| 19/11 | 57 | 101 | #119 |
| 22/11 | 58 | 114 | #163 |
| 27/11 | 60 | 114 (116 números) | #174 |
| 08/12 | 60 | 108 (116 números) | #206 |

**Hoy en `main`** (según `docs/requisitos/totales.md`): 60 filas, **108 historias** (116 números; HU-85, HU-93, HU-102 a HU-104 y HU-108 a HU-110 son huecos) y **272 criterios de aceptación**. De los 116 números, 46 están hechos, 54 integrados y 16 descartados. Antes de #206 eran 114 historias y 290 criterios.

### Qué aprendimos

- Escribir historias sin consultar al Product Owner e integrarlas sin su aprobación (06/11) nos obligó a sacar y volver a meter trabajo. Ocho historias (HU-55 a HU-62) salieron de `main` el 06/11 y el 13/11 y volvieron el 21/11. HU-75 y HU-86 a HU-96 entraron y salieron en menos de un día (16/11–17/11).
- Tener historias en dos sitios (el archivo de propuestas) e historias hechas sin fila (HU-54, HU-115 y HU-116) hizo que las cifras no cuadraran entre documentos. Desde el 27/11 las calcula un script y la CI lo comprueba.
- Las revisiones externas encontraron historias que no lo eran (HU-85 y HU-93) y otras repetidas (HU-102 a HU-104 y HU-108 a HU-110). Dejar el número como hueco evitó renumerar. En cambio, reutilizar un número (HU-93 → HU-114) obligó a cambiarlo en el código, las pruebas y la documentación.

## 2.7 Del Product Backlog a cada Sprint Planning

En cada planning, el Sprint Backlog del acta nombra las filas del [Product Backlog](../scrum/product-backlog.md) y las historias que se eligen, con sus horas estimadas. Desde el 07/12 cada issue y pull request está además en el milestone de su sprint, así que en GitHub se puede ver qué entró en cada uno.

| Sprint | Filas o historias elegidas en el planning | Dónde |
|---|---|---|
| 1 | Las filas del MVP (1–12 y 15–18), repartidas en 12 iteraciones | [sprint-1.md](../scrum/sprints/sprint-1.md) e [iteraciones](../scrum/sprints/iteraciones/) |
| 2 | Fallos de la revisión, criterios, prioridades y HU-17 | [sprint-2.md](../scrum/sprints/sprint-2.md) |
| 3 | Tareas para entender el código; HU-54 | [sprint-3.md](../scrum/sprints/sprint-3.md) |
| 4 | HU-63 a HU-73, diseño de HU-74 a HU-84 y HU-85 (hoy RNF-01) | [sprint-4.md](../scrum/sprints/sprint-4.md) |
| 5 | HU-86 a HU-101, HU-105 a HU-107, HU-111 a HU-116 (filas 48 a 57), y las ampliaciones pendientes de los Sprints 3 y 4 | [sprint-5.md](../scrum/sprints/sprint-5.md) |

## 2.8 Uso de GitHub

| Qué | Cómo lo usamos | Dónde |
|---|---|---|
| **Issues** (69: 63 cerrados y 6 abiertos el 16/12) | Fallos, tareas, dudas e historias, con plantillas (historia, fallo, tarea y duda de historia) y etiquetas (`bug`, `tarea`, `documentación`, `historia`, `entrega-final`, `iteracion-12`…). Al principio también se usaron para preguntas sueltas, que deberían haber acabado en los criterios de una historia | [Issues](https://github.com/riverri/Better-Web-de-Apuestas/issues), `.github/ISSUE_TEMPLATE/` |
| **Milestones** | Sprint 1 a Sprint 5 y Entrega final. Se crearon el 07/12 y se asignó cada issue y PR a su sprint por fechas: muestran lo que pasó, no lo que se planificó. Los cinco de los sprints están cerrados. «Entrega final» sigue abierto, con 24 elementos cerrados y 6 abiertos | [Milestones](https://github.com/riverri/Better-Web-de-Apuestas/milestones?state=closed) |
| **Pull requests** (155 hasta el #227: 145 fusionados, 9 cerrados sin fusionar y 1 abierto) | Todo cambio de código entra por PR, con la plantilla `.github/pull_request_template.md` y `Closes #N` para cerrar su issue. Desde el 07/12, `main` está protegida: hace falta la aprobación de otro miembro y la CI en verde. Los 18 PR fusionados desde entonces (#206 a #226) tienen la aprobación de otro miembro | [CONTRIBUTING.md](../../CONTRIBUTING.md) |
| **Actions** | `ci.yml`: compila y prueba con H2 (`build`), con PostgreSQL (`postgresql`), mutación con PIT (`mutacion`) y accesibilidad con Playwright y axe (`accesibilidad`), y comprueba que los totales están al día. `wiki.yml` publica la wiki. `vigilancia.yml` abre un issue si la web publicada deja de responder | `.github/workflows/` |
| **Wiki** | Se escribe en `docs/wiki/` y se publica sola en cada cambio de `main`, junto con las actas de los sprints y los diagramas UML | [Wiki](https://github.com/riverri/Better-Web-de-Apuestas/wiki) |
| **Dependabot** | Una vez al mes abre PR con las versiones nuevas de Maven, npm y GitHub Actions. Pasan la CI como cualquier otro | `.github/dependabot.yml` |
| **Projects y grafo** | El tablero de GitHub Projects hasta el Sprint 3; desde el Sprint 4, el [grafo del equipo](https://grafo-better.vercel.app) | [decisión 0003](../decisiones/0003-seguimiento-en-el-grafo.md) |
| **Discussions** | Tres hilos al principio del proyecto (prioridades de los equipos, ideas de funcionalidades y una pregunta) | [Discussions](https://github.com/riverri/Better-Web-de-Apuestas/discussions) |
| **Release** | Pendiente: la release final con la memoria, y las etiquetas `sprint-1` a `sprint-5` ([#189](https://github.com/riverri/Better-Web-de-Apuestas/issues/189)). El 16/12 el repositorio no tiene ninguna release ni ninguna etiqueta | — |

**Lo que salió mal y qué haríamos distinto:**
- **Milestones que no se crearon a tiempo.** Estaban previstos desde el Sprint 2 y no se crearon hasta el final; el Sprint Backlog se llevó en el grafo.
- **Commits directos a `main`.** `main` no se protegió hasta el 07/12, y antes entraron cambios sin PR, algunos desde la web de GitHub. Lo protegeríamos desde el primer día.
- **PR muy grandes y fusionados por su autor** (defecto B-03 de la revisión interna). Por ejemplo, el 21/11 se fusionaron cinco PR en otro orden y el baccarat no llegó a `main`.
- **Issues sin responsable.** Asignaríamos cada issue a una persona al crearlo.

## 3. Otras tareas de gestión: revisiones técnicas formales y riesgos

### 3.1 Revisiones técnicas formales (RTF)

Todas están en [`docs/RTFs/`](../RTFs/), con un índice en su [README](../RTFs/README.md).

**Las que hicimos a otros grupos:**

| Fecha | Proyecto | Revisores | Dictamen | Documentos |
|---|---|---|---|---|
| 26/11 | Renfe | Carlos Jurado y Carlos Martín-Salas | Aceptada con cambios, sin reunión posterior | [Informe](../RTFs/RENFE/RTF%20-%20Renfe.md) y [acta](../RTFs/RENFE/Acta_%20RFT_RENFE.md) |
| 29–30/11 | Planificador de Estudios (grupo 6) | David Ortega y Jaime Martín | Aceptar con modificaciones, sin nueva RTF | [Informe](../RTFs/PlanificadorEstudios/2026-11-29-rtf-planificador-de-estudios.pdf) y [acta de la reunión](../RTFs/PlanificadorEstudios/2026-11-30-acta-rtf-planificador-de-estudios.md) |

**Cómo las preparamos:** Los criterios salieron de la teoría de la asignatura: Scrum, historias de usuario, Product Backlog, pruebas, gestión de riesgos y RTF. Por ejemplo, el informe de Renfe recoge en su apartado 2 qué se revisa y con qué referencias. Cada hallazgo se clasificó por gravedad (graves, moderados y leves en la del Planificador) y se convirtió en una acción de seguimiento. Nos centramos únicamente en los aspectos que cubre la asignatura, ya que son la base de todo proyecto de software más allá del propio código. Durante la reunión con el equipo revisado fuimos punto por punto comentando y debatiendo sobre los distintos hallazgos encontrados, algunos de ellos no eran relevantes o eran de menor importancia y se descartaron y otros se marcaron como puntos a mejorar que debían ser tratados con mayor o menor brevedad.

**Renfe (Carlos Jurado y Carlos Martín-Salas).** La revisión es del 26/11, sobre la rama `main` del grupo. Se revisaron las historias de usuario, el backlog y el diario, la gestión de riesgos, las pruebas, el equipo y la documentación de los Sprints 1 a 5. El [acta](../RTFs/RENFE/Acta_%20RFT_RENFE.md) recoge los problemas por artefacto, los aspectos positivos, el dictamen y el plazo de resolución (01/12), con la conformidad de los dos equipos. El [informe](../RTFs/RENFE/RTF%20-%20Renfe.md) ordena esos mismos problemas en 21 hallazgos (RNFE-01 a RNFE-21), cada uno con su impacto, su gravedad (alta o media), la acción recomendada y el responsable. Su apartado 2 cita las referencias usadas: la documentación de clase, la Guía Scrum 2020, INVEST y Pro Git, entre otras. Carlos Martín-Salas subió el informe el 30/11 (dentro del PR #178) y Carlos Jurado, el acta el 04/12 (PR #201). La IA se usó para redactar el informe, no para encontrar los hallazgos (apartado 5.5). El informe indica que la duración no se apuntó. *A completar por Carlos Jurado y Carlos Martín-Salas: cuántas horas llevó y cómo se repartieron el trabajo; el repositorio no lo guarda.*

**Planificador de Estudios (David Ortega y Jaime Martín).** David hizo el primer borrador del informe, con ayuda de Claude Code, a partir del repositorio del grupo 6 (versión del commit `6169443`) y de los criterios de la teoría. Jaime lo revisó y aportó algunos matices. En la reunión del 30/11 lo presentaron los dos: David como jefe de revisión y registrador, y Jaime como revisor. Los nueve defectos leves quedaron sujetos al tiempo disponible del equipo revisado, y los participantes dieron su conformidad en la reunión. En total llevó unas 5 horas entre los dos.

**Las actas:** La redacción formal de las actas fue realizada con ayuda de la IA en menor medida (solo para ayudarnos en cómo estructurar las ideas y corregir nuestra redacción), con el fin de lograr unas actas decentes que puedan ser leídas y revisadas por personas externas al equipo de desarrollo y poder entender cuál ha sido nuestra evolución a lo largo de este proyecto. Además de poder observar cómo hemos corregido e integrado esos hallazgos encontrados por los equipos revisores. Y en las actas de RTF realizadas como revisores, poder mostrar qué puntos se deben revisar a la hora de corregir la documentación de un proyecto de software.

**Las que nos hicieron:**

| Fecha | Quién | Dictamen | Seguimiento |
|---|---|---|---|
| 27/11 | Grupo Taller | Aceptado con cambios (21/27) | [Compromisos y qué se hizo](../RTFs/Taller/2026-11-27-seguimiento.md) e [informe completo](../RTFs/Taller/Informe%20Completo.pdf) |
| 28/11 | Revisión interna (Jing Li) | Aceptado con modificaciones: 15 defectos, 3 altos | [Seguimiento de cada defecto](../RTFs/Taller/2026-11-28-seguimiento-revision-interna.md) |
| 28/11 | Grupo GoodReads (grupo 3) | El informe no da dictamen | [Acta y seguimiento](../RTFs/GoodReads/2026-11-28-acta-rtf-goodreads.md) (#206) |

Cada seguimiento dice, hallazgo a hallazgo, qué se corrigió, cuándo y dónde comprobarlo, y qué quedó pendiente. Las acciones más importantes que salieron de ellas:
- totales calculados por un script que la CI comprueba
- historias duplicadas o que no lo eran, descartadas
- plan de riesgos rehecho
- protección de `main`.

### 3.2 Gestión de riesgos

El plan es la página [Gestión de riesgos](https://github.com/riverri/Better-Web-de-Apuestas/wiki/Gestión-de-riesgos) de la wiki. Tuvo tres versiones:

| Versión | Qué cambió |
|---|---|
| 16/10 | Primera identificación de riesgos |
| 01/11 | Método de Boehm con la tabla SQAS-SEI, riesgos de la IA (R19 a R22) y plan RSGR (reducción, supervisión y gestión) de los 4 intolerables |
| 07/12 | Lo que pidieron las tres RTF (#206). Contexto al día, riesgos que se solapaban unidos (R19 en R07 y R22 en R02), 9 riesgos nuevos de incidencia baja, una sección de riesgos que ya son problemas, plan RSGR completo de los 12 intolerables y altos, e indicadores medibles |

**Justificación de cada riesgo** ([#196](https://github.com/riverri/Better-Web-de-Apuestas/issues/196)):
- La descripción de cada riesgo dice qué consecuencia tendría si ocurre.
- La probabilidad y la gravedad tienen un motivo, sacado de lo que pasó en el proyecto. Por ejemplo, R12 (caída del despliegue) es probable porque el 25/11 Render reinició la web por falta de memoria.
- La exposición es probabilidad × gravedad.
- Los planes se ajustaron para que fueran realistas: PR de 400 líneas como máximo, que se revisan en unas tres horas al ritmo medido, y el repaso de la defensa justo después del simulacro, no al final.

**Cómo se hizo el seguimiento:**
- en cada retrospectiva, una tabla «Seguimiento de riesgos» en el acta del sprint
- todo reunido en la sección 6 del plan.

Los riesgos que se hicieron reales, sobre todo en el Sprint 5, se tratan como problemas, cada uno con su acción inmediata:
- conflictos al integrar
- caída del despliegue
- errores en la lógica del dinero
- requisitos duplicados
- la clave de la API vista en una captura.

## 4. Estrategia de pruebas

Este apartado explica **cómo y para qué** usamos las pruebas, no solo qué herramientas hay. El detalle de cada herramienta está en la wiki: «Pruebas y calidad» (`docs/wiki/Pruebas-y-calidad.md`). La lista de fallos está en «Revisión de fallos» (`docs/wiki/Revisión-de-fallos.md`).

### 4.1. Idea general

Estos son los tres objetivos de nuestra estrategia de pruebas:

1. **Comprobar cada criterio de aceptación.** Nuestra [Definition of Done](../scrum/proceso.md) exige registrar cada criterio con su prueba. El apartado 4.2 distingue los criterios automatizados, los manuales y los que aún no se cumplen.
2. **Cada fallo arreglado deja una prueba de regresión.** La prueba reproduce el fallo. Desde la revisión de noviembre se comprueba además que falla con el código anterior y pasa con el arreglo. Así el fallo no puede volver sin que nos enteremos.
3. **Nada entra en `main` con la CI en rojo.** Cada pull request pasa las mismas comprobaciones (apartado 4.5).

**Sobre TDD.** Las tres reglas de Robert C. Martin y el ciclo rojo → verde → refactorizar piden escribir la prueba *antes* que el código. No tenemos pruebas de que lo hiciéramos así: en el historial de git, la prueba y el código que la hace pasar entran en el mismo commit en los casos que revisamos (por ejemplo, `7720758` de la novena depuración, en #169, trae juntos el arreglo de `PrediccionService` y `AnularPrediccionDineroTest`). Por eso **no llamamos TDD a nuestro proceso**. Nuestras pruebas son:

- **pruebas de aceptación**, escritas a la vez que la historia o justo después (véase 4.2),
- **pruebas de regresión**, escritas al arreglar cada fallo. Aquí sí hay un paso «rojo»: en las revisiones de noviembre se comprobó que las pruebas nuevas fallan con el código anterior (lo dice cada sección de `docs/wiki/Revisión-de-fallos.md`). Pero el código original ya existía, así que tampoco es TDD en sentido estricto.

### 4.2. Pruebas de aceptación por criterio

La [matriz de trazabilidad](../requisitos/trazabilidad.md) recoge el estado de cada criterio activo (**CA-xx.y**) y cómo se comprueba. Ejemplo: CA-03.2 («la suma de 1/cuota es siempre mayor que 1») → `CalculadoraCuotasTest.laCasaSiempreTieneMargen` y `.conVolumenLaCasaSigueTeniendoMargen`.

De los **272 criterios** de las [historias de usuario](../requisitos/historias-de-usuario.md), 13 corresponden a las ocho historias descartadas por alcance (HU-15, HU-16 y HU-38 a HU-43). Los **259 restantes** se distribuyen así:

| Historias | Criterios | Prueba automática | Prueba manual | Sin cumplir |
|---|---:|---:|---:|---:|
| 46 hechas | 100 | 96 | 4 | 0 |
| 54 integradas | 159 | 157 | 0 | 2 |
| **100 en total** | **259** | **253 (97,7 %)** | **4** | **2** |

- De los 253 criterios automatizados, 249 citan al menos un método JUnit. Hay 482 referencias a 414 métodos distintos, ya que un método puede comprobar varios criterios. En 132 criterios se citan dos o más métodos.
- Los otros 4 (CA-97.1, CA-97.2, CA-99.2 y CA-99.3: teclado y ampliación) se comprueban en un navegador real con `a11y/comprobar.js`.
- Los 4 manuales dependen del navegador: la web a 390 px (CA-09.1 y CA-09.2), la ganancia potencial calculada con JavaScript (CA-29.2) y la confirmación antes de eliminar la cuenta (CA-18.1).
- Los dos criterios sin cumplir pertenecen a HU-107. Falta mostrar el alcance y la duración del bloqueo (CA-107.2) y aplicar la caducidad con devolución del coste (CA-107.4).

La matriz no se mantiene «de memoria». `scripts/totales.py --comprobar` se ejecuta como primer paso de la CI y falla si una prueba citada en la matriz no existe (defecto B-07 de la revisión técnica interna).

### 4.3. Pruebas de regresión por fallo

Los fallos salieron de varias revisiones: el informe inicial (F-01 a F-14), una revisión completa del código (N-01 a N-20), la revisión final de noviembre (R y A) y las depuraciones cuarta a novena (D4 a D9). La [revisión de fallos](../wiki/Revisión-de-fallos.md) registra los 102 fallos. Para 92 se documenta una prueba de regresión.

| Origen | Fallos | Con prueba de regresión | Sin prueba (motivo) |
|---|---:|---:|---|
| Informe y revisión del código (F, N) · issues #34–#67, cerrados | 34 | 34 (según la wiki) | — |
| Revisión final, depuraciones 4.ª a 9.ª (R, A, D4–D9) | 68 | 58 | 10 |
| **Total** | **102** | **92** | **10** |

Los 10 sin prueba automática:

- **No son fallos de código:** R-04 (limitación aceptada), R-12 (un archivo subido por error) y D6-02 (configuración del despliegue).
- **Son visuales** (octava depuración, en un navegador): D8-01, D8-02, D8-04 y D8-05 (enlace, contraste, nombres largos, modo oscuro).
- **No se reproducen en H2:** D5-12 y D9-04 solo pasan en PostgreSQL.
- **Se quedó sin prueba:** D4-15 (doble envío al crear el equipo fantasy).

Cómo se organizan:

- Para los 34 primeros, la wiki dice que se añadieron 34 pruebas nuevas. Muchas están en `RevisionFallosWebTest` (26 pruebas), con un comentario `// --- F-01: …` encima de cada una; otras, en la clase de su tema (por ejemplo, F-02 en `ConcurrenciaSaldoTest`). Buscando el identificador en `src/test`, 32 de los 34 (13 F y 19 N) se citan en el código de alguna prueba.
- Desde la revisión final, la tabla de la wiki da la clase y el método de cada fallo. Por ejemplo, D5-01 → `QuintaDepuracionApuestasTest.unaApuestaQuePasaALaSupercuotaAlCambiarElImporteNoSePuedeCobrarAntes`.
- Hubo también fallos de integración y de despliegue (I-01 y D-01). Las pruebas no los cubren. I-01 se arregló en #140 y #131 y con un cambio de proceso: fusionar los PR de uno en uno esperando a la CI (retrospectiva del Sprint 5). D-01 se arregló con configuración (#103).

### 4.4. Diseño de las pruebas

**Tipos de prueba** (recuento de métodos en `src/test/java` el 14/12/2026, commit `e739754`):

| Tipo | Clases | Pruebas | Qué hacen |
|---|---:|---:|---|
| Unitarias (sin Spring) | 32 | 171 | Una clase sola, sin base de datos ni web. Ej.: `CalculadoraCuotasTest`, `LmsrTest`, `ManoBlackjackTest`, `UsuarioTest` |
| Web con MockMvc (`@SpringBootTest` + `MockMvc`) | 73 | 557 | Arrancan la aplicación con H2 y simulan peticiones HTTP como un usuario: `get("/eventos").with(user(...))`, `post(...).with(csrf())`. Ej.: «Ana inicia sesión, apuesta 10 y su saldo baja 10» (`ApuestaWebTest`) |
| Con Spring, sin MockMvc | 22 | 66 | Llaman a los servicios directamente: concurrencia, caché, arranque, la prueba aleatoria del dinero |
| **Total** | **127** | **794** | |

Decisiones de diseño:

- **Base de datos.** Las pruebas usan H2 en memoria, creada con **las mismas migraciones Flyway** que la base de datos real (`src/test/resources/config/application.properties`). En la CI, el trabajo `postgresql` pasa **las mismas pruebas contra PostgreSQL 17**. Así se comprueba que las migraciones de `db/migration/postgresql` siguen al día. Lo añadimos en el Sprint 12 (commit `7afeadc`, 02/10).
- **Aislamiento con `@Transactional`.** 72 de las 95 clases con Spring llevan `@Transactional` a nivel de clase: todo lo que hace la prueba se deshace al terminar, y las pruebas no dependen del orden.
- **Sin `@Transactional` a propósito** en las pruebas de concurrencia (como `ConcurrenciaSaldoTest`): cada operación va en su propia transacción, como en la aplicación real. Esas clases limpian sus datos en `@AfterEach`.
- **La hora.** La aplicación recibe un `Clock` en hora de Madrid (F-01). Las pruebas crean los partidos con horas relativas a `Hora.ahora()` (clase de ayuda en `src/test/java/.../Hora.java`), así no fallan en un servidor en UTC. Donde el tiempo importa de verdad se usa un **reloj de prueba que solo avanza cuando lo dice la prueba**: `RelojMovil` en `InvariantesDineroTest` y un `Clock` propio en `LimitePeticionesTest`.
- **Sin Internet.** Las API externas (football-data, CoinGecko) se sustituyen por un servidor falso (`MockRestServiceServer`) en `FootballDataClienteTest` y `CoinGeckoClienteTest`. La descarga automática de precios está apagada en las pruebas.
- **Concurrencia.** 8 clases (11 pruebas) lanzan varias peticiones a la vez con hilos: doble clic al apostar (`ConcurrenciaSaldoTest`, F-02), al bloquear en una liga (`BloqueoConcurrenteTest`), al fichar (`FantasyConcurrenteTest`), al comprar (`CompraPrediccionConcurrenteTest`), registro simultáneo (`RegistroConcurrenteTest`), alertas (`AlertasConcurrenteTest`), ligas (`LigasConcurrenteTest`) e interbloqueo entre combinadas (`InterbloqueoCombinadaTest`, D7-01). Varias solo fallaban en PostgreSQL, por eso es importante el trabajo `postgresql` de la CI.
- **«El dinero siempre cuadra».** `InvariantesDineroTest` (#126) es una prueba aleatoria hecha a mano, al estilo de las *property-based*. Crea usuarios, partidos, ligas, mercados y quinielas, y hace **800 operaciones al azar** (apostar, cancelar, corregir resultados, anular, retos, quinielas, cobros anticipados, bloqueos, bajas…). Después de cada una comprueba 13 invariantes: el saldo de cada usuario es la suma de sus movimientos, el dinero total solo cambia por causas conocidas, las cuentas de la casa cuadran, etc. Usa una semilla fija (20261119) que se imprime; si falla, da la semilla y las últimas operaciones para repetirla. Encontró un fallo real: D4-01 (no se podía borrar una liga con bloqueos).
- **Número de consultas.** `ConsultasWebTest` y `ConsultasExtraWebTest` cuentan las consultas SQL de las páginas con pocas filas y con más filas. Detectan el problema «N+1»: *Mis apuestas* pasaba de 26 a 76 consultas con 10 apuestas más; ahora hace 14 siempre (#158).

**Pruebas en un navegador real** (carpeta `a11y/`, Playwright + axe):

- `comprobar.js`: reglas WCAG 2.1 A y AA de axe en las páginas principales, en modo claro y oscuro; una apuesta solo con el teclado y el foco siempre visible; sin desplazamiento lateral a 320 px ni al 200 % (HU-97 a HU-101, #120).
- `e2e.js`: el recorrido de un jugador de principio a fin (registrarse, verificar el correo, apostar, cancelar, combinada, resolver y cobrar, supercuota, liga con bloqueo, quiniela, recuperar la contraseña). MockMvc prueba cada pieza; esto prueba que juntas funcionan (#142).

**Calidad de las propias pruebas:**

- **Cobertura con JaCoCo** (#121): mide qué líneas y ramas recorren las pruebas.
- **Mutación con PIT** (#142, perfil `mutacion` del `pom.xml`): cambia el código a propósito (un `>` por un `>=`, un `+` por un `-`…) y mira si alguna prueba falla. Cubrir una línea no es comprobarla; PIT mide lo segundo. Se aplica a la lógica con pruebas unitarias (cuotas, LMSR, casino, formato…), no a los controladores, porque PIT con Spring tarda demasiado (decisión 0004, `docs/decisiones/0004-umbrales-de-calidad-en-la-ci.md`).

### 4.5. Integración continua

`.github/workflows/ci.yml` se ejecuta en cada pull request y en cada cambio de `main`. Tiene cuatro trabajos:

| Trabajo | Qué hace | Falla si… |
|---|---|---|
| `build` | `scripts/totales.py --comprobar`; después `./mvnw verify`: todas las pruebas con H2, JaCoCo, Checkstyle y SpotBugs. Publica el resumen de cobertura y el informe como artefacto | una prueba falla, la matriz cita una prueba que no existe, la cobertura baja del **90 % de líneas o 75 % de ramas**, hay un error de estilo o un fallo de SpotBugs de prioridad alta |
| `postgresql` | Las mismas pruebas (`./mvnw test`) contra PostgreSQL 17 | una prueba falla en PostgreSQL |
| `accesibilidad` | Arranca la aplicación con datos de demostración y ejecuta `comprobar.js` y `e2e.js` en Chromium | axe encuentra una infracción WCAG 2.1 AA o falla el recorrido |
| `mutacion` | PIT sobre la lógica con pruebas unitarias | se detecta menos del **80 %** de las mutaciones |

Los umbrales se fijaron en #142 (decisión 0004, `docs/decisiones/0004-umbrales-de-calidad-en-la-ci.md`), un poco por debajo de lo que había entonces, para que un PR normal no falle por una décima. Antes solo se exigía que las pruebas pasaran, y la cobertura «se veía, pero nadie la miraba».

La CI nos ayudó de verdad en el incidente I-01 (21/11): se probó en local `main` con los PR pendientes juntos (584 pruebas en verde) y se fusionaron de uno en uno esperando a la CI. El fallo no llegó a producción.

Aparte, el trabajo `vigilancia.yml` consulta cada hora `/actuator/health` en la web publicada y abre un issue si no responde.

### 4.6. Recuento de pruebas y resultados por fecha

| Medida | Valor | Fuente |
|---|---:|---|
| Pruebas JUnit en el código | **794 en 127 clases** | [Totales](../requisitos/totales.md) verificados con `python3 scripts/totales.py --comprobar` el 14/12/2026 (`e739754`) |
| Criterios con prueba automática | **253 de 259 (97,7 %)**, 4 manuales y 2 sin cumplir | [Matriz de trazabilidad](../requisitos/trazabilidad.md) del mismo commit |
| Resultado de `./mvnw -B verify` | 783 pruebas: 0 fallos, 0 errores, 0 omitidas. «All coverage checks have been met». BUILD SUCCESS en 4 min 54 s | ejecutado el 07/12/2026 sobre `main` (`809ac11`) |
| Cobertura de líneas | **92,2 %** (7.529 de 8.170) | `target/site/jacoco/jacoco.csv` (07/12/2026) |
| Cobertura de ramas | **79,3 %** (2.663 de 3.358) | ídem |
| Cobertura de instrucciones | 92,9 % (42.077 de 45.301) | ídem |
| Mutaciones detectadas (PIT) | 82,6 % de 603 (21/11; al empezar, 41 % de 317) | `docs/wiki/Pruebas-y-calidad.md`; no se ha vuelto a medir para esta memoria |
| Fallos con prueba de regresión | 92 de 102 | `docs/wiki/Revisión-de-fallos.md` |

La ejecución de Maven y la cobertura de JaCoCo del 07/12 corresponden a las 783 pruebas anteriores al PR #206. La cobertura es solo la del código de la aplicación (`src/main/java`): JaCoCo no mide las clases de prueba. Está por encima de los mínimos de la CI (90 % de líneas y 75 % de ramas). Ha bajado algo desde la cifra que da la wiki a 22/11 (93,9 % de líneas y 82,0 % de ramas). No hemos analizado la causa en detalle. Los paquetes con menos cobertura son `usuarios` (84,7 % de líneas y 67,8 % de ramas), `gestion` (86,8 % y 71,4 %), `mercados` (88,7 % y 63,8 %) y `prediccion` (89,5 % y 73,9 %).

Evolución del número de pruebas: 359 en 58 clases el 15/11 (`docs/RevisionTests.md`), 584 el 21/11 (incidente I-01), 783 en 126 clases el 28/11 y 794 en 127 clases tras las 11 pruebas añadidas en el PR #206.

### 4.7. Qué haríamos distinto

- **Probar primero de verdad.** Escribir la prueba de cada criterio antes del código y hacer un commit en rojo. Así el historial demostraría TDD, y no solo pruebas de aceptación y de regresión.
- **PostgreSQL desde el principio en local.** Varios fallos (D5-12, D9-04, los interbloqueos de D7) solo pasaban en PostgreSQL. Con Testcontainers se podrían reproducir en el ordenador de cada uno, no solo en la CI.
- **Umbrales de calidad desde el primer sprint.** JaCoCo (#121), PIT y los umbrales (#142) llegaron en noviembre. Al empezar con PIT solo se detectaba el 41 % de las mutaciones.
- **Automatizar lo visual que quedó manual.** Los criterios a 390 px (CA-09.x) y los fallos visuales de la octava depuración podrían comprobarse en `comprobar.js`, que ya revisa 320 px y el contraste.

## 5. Uso de IA generativa

Casi todo el código de Better y buena parte de la documentación se hicieron con IA generativa. Este apartado cuenta con qué herramientas, para qué, cómo se le pedía el trabajo y qué aprendimos. Todo lo que sigue sale del repositorio: ramas, pull requests (PR), commits, actas y documentos. Lo que el repositorio no guarda (las conversaciones y los prompts) está marcado para que lo complete el equipo.

### 5.1 Herramientas y cómo se usaron

| Herramienta | Quién | Cómo se nota en el repositorio | Para qué |
|---|---|---|---|
| **Claude Code** | Jing Li (cuenta `riverri`) | Rama `claude/jolly-meitner-54f1i5`. Los PR terminan con «Generated by Claude Code» y el enlace a la sesión | Todo el Sprint 1, las depuraciones, la calidad, la estimación, los riesgos, las actas, la wiki y las presentaciones |
| **Claude Code** | David Ortega (cuenta `davidortega75`) | Ramas `feature/…`, `codigo/…` y `docs/…`. Los PR terminan con «🤖 Generated with Claude Code» | La ampliación (casino, anuncios, movimientos, predicciones, cripto, baccarat y fantasy), los comentarios del código y documentos de gestión |
| **Codex** | Cuenta `Charlie2S` (los commits de esas ramas los firma Carlos Martín-Salas) | Ramas `codex/…`. Un commit del 19/11 se llama «docs: verificar subida desde Codex» | Entorno de pruebas, cash-out y bloqueos de liga, optimización, registro auxiliar e historias HU-101 a HU-115 |
| **Claude** | Cuenta `CJ-C17` (Carlos Jurado) | Ningún commit al proyecto, se usó para explicar código y detectar posibles bugs que serían comunicados a otros miembros del equipo | Para intentar entender la parte del código/test más importante en el proyecto e intentar buscar algún posible bug y comunicarlo al grupo (no se encontró ninguno), además de tratar de ayudar en las depuraciones |
| **ChatGPT** | Cuenta `jaimemes1` (Jaime Martín) | Utilizado únicamente para entender los cambios a grandes escalas realizados por otros usuarios, no se ha empleado para ningún commit |


**Cómo se trabajaba con Claude Code.** Jing Li trabajó casi todo el proyecto en **una sola sesión** de Claude Code, la que enlaza el PR #1. Esa sesión está enlazada 114 veces en commits y descripciones de PR, del 01/10 al 07/12. Una segunda sesión hizo el arreglo de Render (#103 y #104). La IA escribía el código, las pruebas y la descripción del PR, y abría el PR contra `main`.
**Cómo se trabaja con Codex:** El flujo de trabajo con una ia generativa de este estilo es bastante simple, previamente antes de empezar a generar código y enviar prompts, se debe realizar la documentación adecuada a las implementaciones que se va a realizar si no se han hecho y posteriormente se inicia el proceso. Nosotros hemos usado una única sesión por cada rama del proyecto para que fuesen sesiones de un tamaño estándar, posteriormente se le pide a la propia IA que realice una planificación para implementar las funcionalidades que quieres realizar. Luego se revisa que la planificación sea correcta y posteriormente se le pide que poco a poco vaya implementando cada cambio y cuando sea necesario, normalmente tras finalizar alguna funcionalidad se le pide (o se hace manualmente) que haga un commit y si se ha finalizado esa rama un pull request

**PR por herramienta.** En GitHub hay 155 PR (16/12, hasta el #227). 12 son de Dependabot, que actualiza dependencias y no es IA generativa. De los 143 que abrieron personas:

| Origen | PR | Fusionados | Líneas añadidas / quitadas (fusionados) |
|---|---:|---:|---:|
| Claude Code (93 de ramas `claude/…` y 27 de otras ramas con la marca de Claude Code) | 120 | 111 | +76.687 / −17.287 |
| Codex (ramas `codex/…`: #127, #128, #164, #165, #170 y #178) | 6 | 6 | +2.711 / −238 |
| Sin marca de IA (#166, #167, #176, #199, #201 y #202; desde el 08/12, #212, #214 a #217 y #221 a #226, que solo cambian documentación) | 17 | 16 | +2.638 / −356 |

Las líneas incluyen documentación y los PR que deshacen otros (por ejemplo #111 y #112), así que dan el orden de magnitud, no el tamaño del producto. Que un PR no tenga marca no prueba que se hiciera sin IA.

**Los commits.** `main` tiene 556 commits el 16/12 (400 sin contar las fusiones). 114 llevan la línea `Co-Authored-By` de Claude (52 de `riverri`, 61 de David Ortega y 1 de la cuenta «Claude», del 15/12). La cifra se queda corta: en el Sprint 1 solo la llevan 17 de los 38 commits de `main` (sin contar las fusiones), aunque todos sus PR salen de la rama `claude/…`. 

### 5.2 Qué partes del código generó la IA

| Trabajo | Cuándo | PR | Qué hizo la IA |
|---|---|---|---|
| **Todo el Sprint 1** | 01/10 y 02/10 | #1 a #23 y #30 | 12 iteraciones, 44 historias y 214 puntos ([sprint-1.md](../scrum/sprints/sprint-1.md)). Unas 13.625 líneas en unas 13 horas de reloj ([estimación](../requisitos/historias-de-usuario.md#estimación)). El MVP quedó completo en la iteración 4. Lo hizo una persona con IA |
| Corrección de los 34 fallos de la primera revisión | 06/10 | #70 | Un arreglo y una prueba por fallo (issues #34–#67), más los criterios de aceptación de todas las historias |
| Comentarios en todo el código | 20/10 y 26/10 | #83, #85 | La tarea del Sprint 3 «comentar el código para saber con certeza lo que ha hecho la IA» también se hizo con IA, se revisó y corrigió por `jaimemes1` |
| Primera ampliación (movimientos, anuncios, casino, predicciones y cripto) | 24/10, integrada el 06/11 | #86 a #90, integradas en #99 | Casi 10.000 líneas en cinco PR abiertos el mismo día. El plan de riesgos lo cita en su contexto: «más de 10.000 líneas añadidas en dos días» |
| Historias de los Sprints 4 y 5 | 16/11 a 22/11 | #106, #113, #120, #125, #131 a #133, #140 | Riesgo, quiniela, seguimiento, supercuota, logros, retos, accesibilidad, baccarat, fantasy… |
| **Nueve rondas de depuración** | 19/11 a 23/11 | #123, #124, #126, #160, #161, #168, #169 | Cada ronda revisa la web con un enfoque distinto (ver 5.3). Desde la cuarta, la [revisión de fallos](../wiki/Revisión-de-fallos.md) cuenta 15, 14, 12 y 12 fallos corregidos, cada uno con su prueba |
| Calidad, seguridad y operación | 19/11 a 21/11 | #121, #142, #150 a #159 | Cobertura con JaCoCo, pruebas de mutación, SpotBugs, cabeceras CSP, límite de envíos, `/actuator/health` |
| Optimización | 22/11 y 23/11 | #165 (Codex), #168, #169 | Paginación, consultas en SQL y cachés. La portada pasó de 1 s a 42 ms y la fantasy de 3,8 s a 159 ms ([sprint-5.md](../scrum/sprints/sprint-5.md)) |
| Cash-out y bloqueos de liga; registro auxiliar | 20/11 y 23/11 | #128, #170 (Codex) | HU-102 a HU-107 entraron sin estimar; se estimaron después en #178, también con Codex. El registro auxiliar es el defecto B-01 (alto) de la revisión interna |

Lo poco que no lleva marca de IA es documentación (los diagramas UML de #199 y los informes de RTF de #176, #201 y #202) y dos funcionalidades del correo (#166 y #167). Además de la documentación relacionada con SCRUM generada por el equipo (planificación, review y retrospectiva) en todo caso ha sido revisada/formateada por IA pero **en ningún caso** ha sido generada por ningún tipo de LLM.

### 5.3 Cómo se diseñaron y afinaron los prompts

Los prompts no se guardaron en el repositorio: no hay ningún archivo de instrucciones para la IA (`CLAUDE.md` o `AGENTS.md`), y las conversaciones están en las sesiones de Claude Code, no en Git. Lo que sigue **se deduce** de los PR y las actas.

**Lo que se ve en el repositorio:**

- **Un encargo por iteración o por historia.** En el Sprint 1, cada iteración tiene su acta con el objetivo, las historias y sus puntos ([iteración 1](../scrum/sprints/iteraciones/iteracion-01.md)), y cada una acaba en un PR. El plan de riesgos fija la regla: «La IA no decide qué se construye: solo se programan historias del Product Backlog con criterios de aceptación» (R21, [Gestión de riesgos](../wiki/Gestión-de-riesgos.md)).
- **El mismo formato de PR para todo.** La plantilla del PR (#1) pide «Qué cambia», «Cómo probarlo» y una lista de comprobación. Los PR de Claude Code la rellenan siempre. Los de Codex la dejan vacía, así que de ellos no queda qué se pidió.
- **Depuraciones con un enfoque distinto en cada ronda.** Las descripciones de los PR dicen cómo se revisó:
  - #123: «revisión completa de la web (rastreo de todas las páginas con los tres roles, envío de formularios con datos raros y lectura del código)»;
  - #124: «Segunda revisión completa del código, por zonas, más un ataque a los formularios con números enormes, negativos y textos de 6000 caracteres»;
  - #126: «Tercera revisión, esta vez transversal»: las páginas y sus errores, las horas y las tareas programadas, y que el dinero cuadre siempre.

  En todas, cada arreglo lleva su prueba. En #124, además, todas las pruebas nuevas fallan con el código anterior.
- **Documentos a partir de fuentes concretas.** Los textos de gestión se pedían a partir de documentos del propio proyecto: «a partir de las actas, los commits y la teoría (tema 9)» ([métricas](../scrum/metricas.md#reflexión-sobre-las-estimaciones)); «tomando como base la RTF del grupo GoodReads y el informe completo del Taller» (#203).
- **Texto de la IA marcado.** Desde el 21/11 (#141), los textos de gestión de la IA van firmados: «*Texto redactado por la IA (Claude)… el equipo puede personalizarlo*». Ver 5.5.

**Cómo se afinó (lo que se ve en el historial):**

- **Estimación, 20/10.** #82 estimaba las horas con IA con porcentajes fijos (30 %, 45 % y 55 % de las horas sin IA). Ese mismo día #83 lo sustituyó por un modelo con datos medidos de la sesión: horas de reloj, tokens y fallos encontrados.
- **Encargos demasiado grandes.** #108 metía 12 historias en un PR de 4.596 líneas. Se deshizo (#112) y se volvió a subir sin el cash-out (#113).
- **Revisión obligatoria.** El 07/12, #205 deshizo #203 y #204 porque se habían fusionado sin revisión, y #206 los vuelve a proponer para que los revise otro miembro.

**Instrucciones permanentes fuera del repositorio (David Ortega).** No escribía las reglas en cada prompt: las dejó fijas en la configuración de Claude Code, en su equipo y no en el repositorio (por eso no hay `CLAUDE.md` en Git):

- **GitHub solo para leer:** la IA trabaja en ramas locales y no hace push, no abre PR ni borra ramas sin una autorización explícita en el chat. Cada subida empieza con una frase suya («sube toda la documentación sin PR», «cierra ramas», «fusiona los PR») y cada parada también («no lo subas todavía»).
- **Reparto de tareas entre modelos:** Claude planifica, revisa y depura. El trabajo mecánico (implementar con una especificación cerrada, escribir pruebas, resumir documentos largos) se delega a otros modelos con un script, y Claude comprueba el resultado y ejecuta él las pruebas.
- **Ir paso a paso:** un plan por pasos acordado al principio, y confirmación antes de pasar al siguiente.

*A completar por Jing Li y Carlos Jurado (lo de David Ortega está arriba y lo de Codex, en 5.1): cómo escribíais los prompts. Por ejemplo: si pegabais la historia con sus criterios, si pedíais primero un plan, en qué idioma, cuánto detalle dabais y qué cambiasteis cuando la IA se equivocaba.*

### 5.4 Ejemplos de diálogos con la IA

El repositorio no guarda las conversaciones. Guarda lo que la IA escribió al final de cada encargo: los PR y los commits. Estos fragmentos son reales y muestran qué se le pidió o cómo respondió:

- **Qué se pidió (#82, 20/10).** La lista de comprobación del PR dice: «Cumple lo pedido: estimación de tamaño y tiempo en las historias, teniendo en cuenta el uso de la IA».
- **Qué se pidió (#203, 07/12).** «Lo que el Scrum Master pidió el 07/12, tomando como base la RTF del grupo GoodReads y el informe completo del Taller.»
- **La IA marca su propio texto (#141, 21/11).** «Los textos son de la IA y van marcados como tales; el equipo puede personalizarlos.»
- **La IA deshace su propio trabajo (#205, 07/12).** «Revierte #203 y #204. Los fusioné yo mismo sin que nadie del equipo los revisara, y eso es justo lo que no debe pasar (defecto B-03 de la revisión interna).»
- **Una regla que se perdió el primer día.** La primera versión del README (#1) decía: «Todo lo generado con IA lo revisa una persona del equipo antes de integrarlo, y el equipo responde de ello. Si un PR incluye contenido generado con IA, se indica en su descripción». En #2, ese mismo día, la IA lo resume así: «se elimina la sección "Uso de IA"».

**Diálogos de David Ortega con Claude Code** (copiados de las sesiones; *(resumido)* indica que el prompt no se conserva literal):

**1. Revisar antes de tocar (08/12).**

- *Prompt:* «revisa el estado del proyecto de GH, mira si se pueden aceptar los pull requests y me dices que cosas faltan sin tocar nada hasta que te confirme»
- *Qué hizo la IA:* consultó GitHub y vio dos PR abiertos (#206 y #207), con la CI en verde y bloqueados solo por falta de aprobación. Los fusionó juntos en una copia aparte para comprobar que no había conflictos, pasó `scripts/totales.py --comprobar` y comprobó que, en el código de la aplicación, #206 solo cambiaba comentarios. Respondió con una tabla y la lista de lo que faltaba para la entrega, sin cambiar nada.
- *Prompt siguiente:* «fusiona los PR»
- *Qué hizo la IA:* aprobó y fusionó #206. La CI de `main` falló en el job de PostgreSQL; leyó el log y vio que era un error 429 de Maven Central (demasiadas peticiones), no del código. Relanzó solo ese job, esperó al verde y después fusionó #207.
- *Qué muestra:* el humano decide cuándo se toca el repositorio, y la IA comprueba cada paso en vez de dar por buena la primera señal.

**2. Revisión del cash-out (21/11).**

- *Prompt (resumido):* revisar el código de los demás que había entrado en `main`, sobre todo el cash-out del PR #128.
- *Qué hizo la IA:* detectó un fallo y lo comprobó con una prueba: apostando fuerte al mismo resultado, cobrando una apuesta y cancelando la otra se ganaba dinero (con 20 de saldo, +1,83 cada vez, repetible). Encontró además que el cash-out solo valía para combinadas, aunque el criterio CA-75.1 decía «simple o combinada».
- *Decisión humana:* abrir issues y un PR con el arreglo: issues #134 a #137 y PR #138, con dos pruebas que fallan sin el arreglo.
- *Qué muestra:* la IA sirve para revisar, no solo para generar; qué se arregla y cómo se comunica al equipo lo decide una persona.

*A completar por los demás miembros: sus propios ejemplos (por ejemplo, el encargo de una iteración del Sprint 1, el de una ronda de depuración o uno de Codex). Según [#187](https://github.com/riverri/Better-Web-de-Apuestas/issues/187), faltan los de Jing y los de Carlos.*

### 5.5 Uso de la IA en las tareas de gestión

| Tarea | Qué hizo la IA | Dónde |
|---|---|---|
| **Actas** | Las doce actas de iteración del Sprint 1. Completó las actas de los sprints con datos del repositorio (Sprint Backlog, seguimiento de acciones y de riesgos). La planificación, la review y la retrospectiva las escribió el equipo, como dice la cabecera de cada acta | [iteraciones](../scrum/sprints/iteraciones/), #98, #105, #117, #118, #173 |
| **Retrospectivas** | Borradores marcados como suyos: «Qué fue bien y qué mejorar» del Sprint 4, añadido en #173 («*Redactado el 27/11…; el equipo puede completarlo*») y el incidente de los PR fusionados en desorden del Sprint 5. El Scrum Master retocó este último el 04/12 y quitó la marca | [sprint-4.md](../scrum/sprints/sprint-4.md), #141, commit `fae7f2c` |
| **Estimación** | El modelo de puntos, líneas, horas sin IA, horas con IA y coste de la IA (#82 y #83). La reflexión sobre las estimaciones está marcada como texto de la IA (#185). En la RTF del 27/11 el equipo reconoció que «las horas y costes se estimaron apoyándose en herramientas de IA» y que desconocía «el origen exacto del cálculo de líneas por historia» | [historias de usuario](../requisitos/historias-de-usuario.md#estimación), [métricas](../scrum/metricas.md#reflexión-sobre-las-estimaciones), [acta RTF](../RTFs/Taller/2026-11-27-acta-rtf.pdf) |
| **Plan de riesgos** | La primera versión (#76, 16/10), la versión RSGR con R19 a R21 (#95, 01/11) y la del 07/12 (#203, deshecha en #205 e integrada el 08/12 con #206) | [Gestión de riesgos](../wiki/Gestión-de-riesgos.md) |
| **RTF** | El informe y el acta de la RTF que hicimos al Planificador de Estudios (#179). El seguimiento de la RTF recibida el 27/11 y de la revisión interna del 28/11 (#173, #174, #177) | [RTFs](../RTFs/) |
| **RTF** | El acta y el seguimiento de la RTF de GoodReads los redactó la IA a partir del informe (#206) que nos dio el grupo y con los comentarios que hicimos al respecto más los cambios que propusimos | [acta](../RTFs/GoodReads/2026-11-28-acta-rtf-goodreads.md) |
| **RTF** | En el informe del grupo RENFE se usó IA para la redacción del mismo pero no para encontrar las sugerencias/cambios que propusimos al grupo  | [RENFE](../RTFs/RENFE/) |
| **Documentación** | La wiki publicada sola (#71), UML y guía del proyecto (#81), presentaciones (#80, #96, #109), reglas de contribución («*Regla propuesta por la IA*», [Cómo contribuir](../wiki/Cómo-contribuir.md)) y la revisión de fallos | [wiki](../wiki/) |



### 5.6 Cuánto costó y cuánto tiempo ahorró

La estimación de cada historia separa las horas con IA en cuatro partes ([historias de usuario, «Estimación»](../requisitos/historias-de-usuario.md#estimación)):

| Parte | Cómo se calcula | Horas en las 46 historias hechas |
|---|---|---:|
| Dirigir a la IA | 0,95 h por cada mil líneas (medido en el Sprint 1: 13.625 líneas en unas 13 h) | 14 |
| Revisar el código | 138 líneas por hora (valor de referencia) | 111 |
| Comprobar los criterios | 10 minutos por criterio | 16 |
| Corregir fallos | 2,5 fallos por cada mil líneas × 1 h (medido: 34 fallos en 13.625 líneas) | 39 |
| **Total con IA** | | **180** |

- **Sin IA** las mismas historias suman unas **1.102 horas**, unas 220 por persona.
- **El coste de la IA** se midió con los tokens de la sesión y las tarifas de la API de Anthropic: 114 $ para programar el Sprint 1 y 47 $ para revisar y corregir los 34 fallos. Salen unos **11,8 $ por cada mil líneas** y unos 180 $ para las historias hechas. Casi todo el coste es contexto que la IA vuelve a leer, no texto que escribe.
- **Límites:** el coste sale de una sola sesión, no incluye documentos ni presentaciones y usa precios de la API, aunque se pagó una suscripción fija ([métricas](../scrum/metricas.md#reflexión-sobre-las-estimaciones), punto 6).
- **Lo más importante:** revisar es la parte más grande (111 de 180 h). El ahorro solo es real si esa revisión se hace.

### 5.7 Los problemas que trajo y qué hicimos

**Lo que dicen las retrospectivas:**

- **Sprint 1.** Una persona hizo las doce iteraciones con IA en dos días. El resto del equipo no lo supo hasta el 6/10, más o menos ([sprint-1.md](../scrum/sprints/sprint-1.md), nota).
- **Sprint 2.** Por la IA, la implementación superó de lejos las expectativas del equipo y el ritmo que podía manejar. Costaba más leer los cambios que desarrollar. El equipo propuso cuidar la calidad y no solo la cantidad: que al menos un miembro entienda, repase y apruebe el código, y que la documentación lleve firma humana. Y apostó por «no delegar a ciegas en nuestras herramientas» ([sprint-2.md](../scrum/sprints/sprint-2.md)).
- **Sprint 3.** La planificación recoge de la retrospectiva anterior la acción de «ser más conscientes del posible uso excesivo de la Inteligencia Artificial». El objetivo del sprint fue que cada miembro supiera explicar al menos un paquete del código. La retrospectiva dice que el ritmo de los primeros sprints «es insostenible en el tiempo», porque solo se puede mantener programando casi todo con IA, y decide hacer menos historias por sprint ([sprint-3.md](../scrum/sprints/sprint-3.md)).
- **Sprint 4.** La regla de que otro miembro apruebe cada PR se cumplió «a medias». R21 sube porque se programaron con IA 11 historias nuevas, unas 4.500 líneas. La acción para el Sprint 5 es «tener más conciencia del uso de la IA» ([sprint-4.md](../scrum/sprints/sprint-4.md)).
- **Sprint 5.** «No se ha llegado a tener una idea precisa de las tareas realizadas por la IA.» Según el acta, sí bajaron los commits de la IA sin revisión humana ([sprint-5.md](../scrum/sprints/sprint-5.md)).

**Los riesgos de la IA** ([Gestión de riesgos](../wiki/Gestión-de-riesgos.md), versión del 01/11):

| Riesgo | Nivel | Qué pasó |
|---|---|---|
| R19 · Uso abusivo de la IA | Alto (exposición 12) | Se hizo real en el Sprint 3 |
| R20 · Subestimación de la capacidad de desarrollo de la IA | Alto (exposición 12) | La retrospectiva del Sprint 2 lo describe: la IA superó de lejos el ritmo que el equipo podía manejar |
| R21 · Pérdida de noción de lo que la IA desarrolla | **Intolerable (exposición 25)**, el más grave del plan | Se hizo real en el Sprint 3 y subió en el Sprint 4. Es el único de la IA con plan RSGR completo: ningún PR sin la revisión de otro miembro que sepa explicarlo, PR pequeños y parar las funcionalidades nuevas hasta ponerse al día |

La RTF de GoodReads señaló que R07, R19 y R21 se solapan y que ningún riesgo cubre la dependencia de la propia herramienta de IA (caídas, límites de uso y coste). La versión del 07/12 (#206) une R19 con R07 y añade R24, la dependencia de la herramienta de IA.

**Lo que encontraron las revisiones.** La revisión técnica interna del 28/11 ([seguimiento](../RTFs/Taller/2026-11-28-seguimiento-revision-interna.md)) dio tres defectos altos que vienen de cómo usamos la IA:

- **B-02:** commits directos a `main`;
- **B-03:** PR fusionados por su único autor, algunos muy grandes;
- **B-04:** el trabajo, concentrado en una cuenta.

GitHub lo confirma. Hasta el 07/12, ninguno de los 109 PR de Claude Code y Codex fusionados tenía una aprobación («Approved») de otro miembro, y 92 de los 103 de Claude Code los fusionó su propio autor. Hoy `main` está protegida: GitHub exige la CI en verde y la aprobación de otro miembro, también a los administradores. La protección se activó el 07/12, y antes entraron 14 commits directos desde el 30/11 (así lo recoge el seguimiento de la revisión interna desde #206). Desde entonces se han fusionado 18 PR (#206 a #226) y todos tienen la aprobación de otro miembro. También quedaron sin borrar ramas ya fusionadas (B-15). La revisión creyó que `codex/optimizacion-fluidez` tenía 25 commits sin integrar, pero había entrado con *squash* en #165: se comprobó y se borraron el 08/12 las 14 ramas ya integradas.

### 5.8 Lo que aprendimos

- **Con IA el trabajo pasa de escribir código a leerlo.** Revisar es la parte más grande de las horas con IA (111 de 180 h), y en el Sprint 2 ya costaba más leer los cambios que desarrollarlos.
- **Ir más rápido que el equipo no es avanzar.** El Sprint 1 se hizo en dos días, pero el resto del equipo tardó días en saber qué había, y el Sprint 3 se dedicó a entender el código. Ese ritmo era insostenible (retrospectiva del Sprint 3).
- **La revisión tiene que ser obligatoria, no solo una buena intención.** Se acordó en el README del primer día, en el Sprint 3 y en el Sprint 4, y aun así GitHub no registra ninguna aprobación en los PR hechos con IA hasta que se protegió `main` (B-02, B-03, #205).
- **La velocidad con IA no sirve para planificar.** Los 214 puntos del Sprint 1 no medían el esfuerzo del equipo. Hay que estimar antes de construir y apuntar las horas reales, también las de dirigir y revisar a la IA ([métricas](../scrum/metricas.md#reflexión-sobre-las-estimaciones)).
- **No delegar a ciegas.** Marcar el texto de la IA y que una persona lo firme hace visible lo que falta por revisar (retrospectiva del Sprint 2).
- **No dejar a la IA hacer el Uso de IA.** Si se encarga la IA de revisar y resumir lo que ella misma ha hecho no sólo no aprendemos sino que no nos sirve de retrospectiva a los desarrolladores.

## 6. Trabajo de cada miembro

Este apartado sale de Git y de GitHub: los commits de `main`, los pull requests (PR), las actas de los sprints, las presentaciones y las RTF. Solo cuenta lo que cada cuenta subió al repositorio. No dice quién tuvo cada idea, quién ayudó en las reuniones o por el chat, ni si se usó IA para hacerlo. Tampoco mide el esfuerzo: un commit puede ser una línea o mil. Por eso **cada persona tiene que revisar y completar su apartado**.

Datos a 07/12/2026 (último commit de `main`: fusión del PR #205).

**Cuentas.** Cada miembro aparece en Git con uno o varios nombres:

| Miembro | Cuenta de GitHub | Nombre en los commits |
|---|---|---|
| Carlos Martín-Salas | Charlie2S | «Carlos Martin-Salas», «Carlos Martín-Salas Larena» y «Charlie2S» (al fusionar con *squash* desde GitHub) |
| Jaime Martín | jaimemes1 | «Jaime Martin» |
| David Ortega | davidortega75 | «David» y «davidortega75» |
| Jing Li | riverri | «riverri» (y «Jing Li» en 28 commits de fusión hechos desde la web de GitHub) |
| Carlos Jurado | CJ-C17 | «CJ-C17» |

Dependabot es un bot: abrió 12 PR para actualizar dependencias y no cuenta para nadie.

**Resumen**

| Miembro | Rol | Principales aportaciones | PR | Commits |
|---|---|---|---|---|
| Carlos Martín-Salas | Equipo de Desarrollo | Revisión del código y de las pruebas; cash-out de combinadas, bloqueos y clasificación de ligas, registro con correo, optimización; RTF de Renfe | 10 | 119 |
| Jaime Martín | Equipo de Desarrollo | Presentaciones de los Sprints 1, 2, 3, 4 y 5; actas de los Sprints 2, 3 y 4; RTF del Planificador de Estudios, revisión de la documentación | 3 | 57 |
| David Ortega | Equipo de Desarrollo | Ideas de la ampliación; ampliación: movimientos del saldo, anuncios, casino, mercados de predicción, cripto, baccarat y liga fantasy; integración; revisión del cash-out; grafo del equipo; RTF del Planificador | 26 | 55 |
| Jing Li | Equipo de Desarrollo | MVP del Sprint 1, accesibilidad, HU-76 a HU-96, depuraciones, calidad y CI, documentación, revisión técnica interna | 95 | 172 |
| Carlos Jurado | Scrum Master y Equipo de Desarrollo | Actas de los sprints, prioridades de las historias, tabla de riesgos, RTF de Renfe, carpeta de RTF | 8 | 106 |

*PR:* abiertos por la cuenta. *Commits:* los que da GitHub a cada cuenta en *Insights → Contributors* el 15/12, sin contar los de fusión.

**Autoría de las historias.** Quién programó cada historia, según el autor del PR o de los commits con los que entró en `main`. Quien escribió la ficha puede ser otra persona. No hay horas por historia, porque no se apuntaron y Git solo dice cuándo se subió cada cosa.

| Historias | Qué son | Quién las programó | Dónde |
|---|---|---|---|
| HU-01 a HU-53, salvo HU-17 y las Won't (HU-15, HU-16 y HU-38 a HU-43) | El MVP del Sprint 1: 44 historias | Jing Li | Iteraciones 1 a 12 del [Sprint 1](../scrum/sprints/sprint-1.md) |
| HU-11 | Registro: la cuenta se crea solo tras confirmar el correo (renegociada) | Jing Li; la versión renegociada, Carlos Martín-Salas | Sprint 1 y PR #167 |
| HU-17 | Recuperar la contraseña | Jing Li | PR #72 |
| HU-54 | Nombres ofensivos | Jing Li | PR #84 |
| HU-55 a HU-62 | Movimientos del saldo, casino (ruleta y blackjack) y anuncios | David Ortega | PR #86 a #90; vuelven a `main` en #125 y #131 |
| HU-63 a HU-73 | Mercados de predicción y cartera de criptomonedas | David Ortega | PR #86 a #90, integradas en #99 |
| HU-74 | Baccarat | David Ortega | PR #132 y #140 |
| HU-75 | Cash-out | Combinadas: Carlos Martín-Salas; simples: Jing Li | PR #128 y #153 |
| HU-76 a HU-80 y HU-84 | Riesgo de la casa, correo de premio, quiniela y ranking por tipo de juego | Jing Li | PR #106 |
| HU-81 a HU-83 | Liga fantasy | David Ortega | PR #133 |
| HU-86 a HU-92, HU-94 a HU-96 y HU-114 | Seguimiento, supercuota, logros, retos, resumen semanal, modo oscuro, beneficio de la casa, estadísticas y exportar el historial | Jing Li | PR #113 (antes #108) y #130 |
| HU-97 a HU-101 | Accesibilidad | Jing Li | PR #119 y #120 |
| HU-105 a HU-107 | Bloqueos de liga | Carlos Martín-Salas | PR #128 |
| HU-111 a HU-113 | Clasificación pública y privada de las ligas y su visibilidad | Carlos Martín-Salas | Commits directos en `main` del 20/11 |
| HU-115 y HU-116 | Recordar el navegador y cambiar el correo | Carlos Martín-Salas | PR #166 (las fichas se escribieron después, el 27/11) |

Jaime Martín y Carlos Jurado no programaron historias. Su trabajo está en las actas, las presentaciones, las prioridades, los riesgos y las RTF (6.2 y 6.5).

Fechas de los sprints: Sprint 1, 19/09–03/10; Sprint 2, 03/10–17/10; Sprint 3, 21/10–03/11; Sprint 4, 04/11–17/11; Sprint 5, 18/11–01/12. Lo que se hizo del 02/12 en adelante va en «Cierre».

### 6.1 Carlos Martín-Salas

**Rol:** Equipo de Desarrollo.

- **Sprints 1 y 2:** no hay commits ni PR suyos en el repositorio. Participo en las reuniones del equipo y en la a priori resolución del problema generado por la IA generativa en el primer sprint, ayudo a rediseñar el proyecto tras la impresionante labor de la IA en el proyecto y lanzo nuevas ideas para ampliar el alcance del proyecto.
- **Sprint 3:**
  - Revisó la estructura de commits generada por la IA (Futuro problema) y estructuró y trato de comprender el código generado en el primer y segundo sprint.
  - Escribió `docs/ResumenCodigo.md` (27/10), el esquema de la carpeta `src`, y `docs/RevisionCódigo1.md` (30/10), con la lógica de los paquetes de cuotas y equipos. Son las dos tareas que le asignó la planificación del Sprint 3.
- **Sprint 4:**
  - Preguntó y revisó como se implemento el código y si se siguió algún modelo parecido a la programación guiada por las pruebas y si habían sido conscientes del método de codificación usado.
  - Revisó test principalmente de código del sprint 1 pero también del sprint 3, revisó mínimamente 2 tests de cada tipo en cada paquete.
  - Escribió `docs/RevisionTests.md` (15/11), un informe de la revisión de las pruebas.
- **Sprint 5:**
  - Creo e implemento nuevas funcionalidades para aportar mayor calidad al proyecto.
  - Optimizo gran parte de los tiempos de carga de la página para aumentar el rendimiento y no lo hizo notar en las HU.
  - PR #127 (19–20/11): entorno local para pasar las pruebas.
  - PR #128 (20/11): cash-out de las combinadas y bloqueos en las ligas. En el mismo PR escribió las historias HU-102 a HU-107.
  - Commits directos en `main` el 20/11: clasificación pública y privada de las ligas (HU-111 a HU-113) y unas veinte optimizaciones de consultas (cuotas en lote, recuentos, índices, filtros en la base de datos).
  - PR #164 (22/11): arreglos de concurrencia, del blackjack y de la liga fantasy con partidos anulados.
  - PR #165 (22/11): rendimiento (paginación de listados, recuentos agrupados, caché de anuncios).
  - PR #166 (22/11): recordar el navegador y gestión del correo de la cuenta. A partir de este código se escribieron el 27/11 las historias HU-115 y HU-116.
  - PR #167 (23/11): la cuenta se crea solo tras confirmar el correo (HU-11 renegociada).
  - PR #170 y commits del 23/11: registro auxiliar sin verificación y comprobación del servidor de correo (SMTP) en el *health check*.
  - RTF a Renfe (26/11), con Carlos Jurado. Subió el informe `RTF - Renfe.md` en el PR #178.
  - PR #178 (29–30/11): junta las historias HU-101 a HU-115 y añade la estimación de HU-102 a HU-114.
- **Cierre:** el 04/12 fusionó cuatro PR de David Ortega (#179, #185, #199 y #200).

**Datos a 15/12:** 10 PR abiertos (9 fusionados). 119 commits en `main` según GitHub (firma como «Carlos Martin-Salas», «Carlos Martín-Salas Larena» y «Charlie2S»). Fusionó 5 PR de otros miembros.

### 6.2 Jaime Martín

**Rol:** Equipo de Desarrollo.

- **Sprint 1:**
  - Participó en las reuniones para decidir la dirección del proyecto después de que la IA realizara gran parte del trabajo para tener listo el MVP, propuso        soluciones para resolver y poder evitar en el futuro un uso excesivo de la IA; de ahí la decisión de realizar la documentación a mano.
  - Realizó la presentación del Sprint 1, que luego sirvió como ejemplo para realizar las demás presentaciones.
- **Sprint 2:**
  - Fusionó los PR #70 (criterios de aceptación y corrección de los 34 fallos de la revisión) y #71 (wiki) el 06/10.
  - Hizo la presentación del Sprint 2 (`Presentación Sprint 2.pptx`, 19/10) teniendo en cuenta todos los cambios.
  - Revisión del Sprint Retrospective 2, para comprobar que detallaba lo realizado en el Sprint 2 y era fiel a la realidad.
- **Sprint 3:**
  - Reescribió la retrospectiva del Sprint 2 y completó el acta del Sprint 3 con sus acciones de mejora (30/10). Es la tarea que le asignó la planificación del Sprint 3.
  - Esa planificación también le asigna el issue #75 (HU-54, nombres ofensivos); el código entró en el PR #84.
  - Realizó la presentación del Sprint 3 respecto a lo realizado en dicho sprint.
  - Revisó los comentarios y la Guía del código hecha por la IA.
  - Comprendió los cambios importantes realizados en los PR por la IA.
- **Sprint 4:**
  - Presentación del Sprint 4 (`presentacion4.pptx`, 15/11 y 17/11, y `presentacion4-final.pptx`, 17/11).
  - Revisión de la documentación junto a la IA, especialmente para entender y comprobar el trabajo ya realizado.
  - Completó el acta del Sprint 4 con las historias propuestas (17/11).
  - Cambió el estado de varias historias a «Por hacer», reincidiendo en la necesidad de realizarlas.
- **Sprint 5:**
  - Escribió una nueva HU-93, «Publicidad de Better» (20/11), que fue completada posteriormente por IA.
  - Presentación del Sprint 5 (`presentacion5.pptx`, 30/11) a partir de lo realizado.
  - Revisión del acta del Sprint 5.
  - RTF al Planificador de Estudios (grupo 6), en la que detallamos la calidad del proyecto y advertimos de riesgos, así como cosas a tener en cuenta.
  - Revisión de la RTF.
  - Reunión con los representantes del grupo 6 para la revisión de la RTF del Planificador de Estudios junto a David Ortega y la retrospectiva del mismo.
- **Cierre:**
  - Actualización del documento sobre las Estimaciones, incluyendo la planificación que realizamos inicialmente de los sprints (10/12).
  - Introducción de la Memoria, que detalla en lo que consiste el proyecto y resume algunas de las funcionalidades de la aplicación Better para comprenderla al     leer la Memoria (10/12).

**Datos a 15/12:** 3 PR abiertos (los 3 fusionados). 57 commits en `main` según GitHub. Fusionó 2 PR de otros miembros.

*En principio todo revisado y ok. -Jaime*

### 6.3 David Ortega

**Rol:** Equipo de Desarrollo.

- **Sprints 1 y 2:** no hay commits ni PR suyos en el repositorio. Participó en las reuniones del equipo de esos sprints. En la sesión de ideas del Sprint 2 ([discusión #74](https://github.com/riverri/Better-Web-de-Apuestas/discussions/74), 16/10) propuso la mayor parte de lo que después fue la ampliación: un casino con blackjack, póker, baccarat y ruleta, mercados de predicción tipo Polymarket, anuncios propios de la plataforma y un tutorial para los usuarios nuevos. También apoyó la liga fantasy que propuso Jing Li. De esas ideas salió buena parte de la ampliación (HU-55 a HU-74 y HU-81 a HU-83), que programó él en los sprints siguientes.
- **Sprint 3:**
  - PR #85 (23–26/10): comentarios explicativos en el código y arreglo para compilar con el compilador de Eclipse. Es la tarea «Comentar el código» que le asignó la planificación.
  - PR #86 a #90 (23–24/10): la ampliación, con código, pruebas y documentación. Son los movimientos del saldo (HU-55), los anuncios internos (HU-60 a HU-62), el casino con ruleta y blackjack (HU-56 a HU-59), los mercados de predicción (HU-63 a HU-68) y la cartera de criptomonedas (HU-69 a HU-73).
- **Sprint 4:**
  - PR #99 (06/11): diez arreglos de la revisión del código de `main`, cada uno con su prueba. Además integra en orden los PR #86 a #90 y arregla los cuatro fallos que la revisión del Sprint 3 encontró en ellos.
  - Commit del 06/11: revisión de la documentación frente a la teoría de la asignatura, acta del Sprint 4, historias propuestas HU-74 a HU-84 y decisión 0003 (seguir el Sprint Backlog en el grafo).
  - **Grafo de seguimiento del equipo (05/11–17/11).** Puso en marcha la aplicación del grafo de tareas: base de datos en Supabase, publicación en Vercel (grafo-better.vercel.app) e importación del proyecto (159 tareas, 7 sprints y 22 riesgos). Después la mantuvo: el 13/11 y el 17/11 actualizó el estado de las historias y corrigió los accesos de los miembros que no veían el proyecto.
  - PR #100 (06/11) y #101 (13/11): quitan de `main` los anuncios, la página de movimientos y el casino hasta que se aprueben.
  - Horas reales del Sprint Backlog en el acta del Sprint 4 (13/11). PR #114 (17/11): enlace de solo lectura del grafo.
- **Sprint 5:**
  - PR #125 y #131 (19–21/11): vuelven a `main` el casino (HU-56 a HU-59), los anuncios (HU-60 a HU-62) y la página de movimientos (HU-55).
  - PR #133 (21/11): liga fantasy (HU-81 a HU-83).
  - PR #132 y #140 (21/11): baccarat (HU-74). El #132 se fusionó en una rama equivocada y el #140 lo volvió a llevar a `main`.
  - **Revisión del cash-out (21/11).** Al revisar el PR #128 detectó que, apostando fuerte al mismo resultado, cobrando y cancelando la otra apuesta se ganaba dinero de forma repetible. Lo comprobó con una prueba y abrió los issues #134 a #137.
  - PR #138 (21/11): arreglo del cash-out (cierra #134), con dos pruebas nuevas que fallan sin el arreglo.
  - PR #141 (21/11): explica en el acta del Sprint 5 y en la wiki la fusión de PR en desorden de ese día (incidencia I-01).
  - Fusionó 7 PR de Dependabot (22/11) y el PR #178.
  - PR #179 (abierto el 30/11): informe y acta de la RTF al Planificador de Estudios. El acta lo nombra jefe de la revisión y registrador.
- **Cierre:**
  - 04/12: revisó qué faltaba según las instrucciones de la entrega final y lo dejó en GitHub como los issues #186 a #198, con las etiquetas `entrega-final`, `prioridad: alta` y `prioridad: baja`.
  - 04/12: PR #185 (reflexión sobre las estimaciones), #199 (diagramas UML al día con la ampliación) y #200 (cómo se estimó en cada Sprint Planning). Fusionó 5 PR de Dependabot y el PR #202.
  - 08/12: revisó, aprobó y fusionó los PR #206 y #207 de Jing Li.

**Uso de IA y supervisión:** casi todo su trabajo (el código de la ampliación, las revisiones, los arreglos y la documentación) lo hizo con un asistente de IA, Claude Code, siempre bajo su supervisión directa y con un control estrecho:

- **Él decidía qué se hacía y en qué orden.** Cada bloque de trabajo empezaba con un plan por pasos acordado con él, y la IA no pasaba al siguiente paso sin su confirmación.
- **Nada llegaba a GitHub sin su permiso.** La IA trabajaba solo en ramas locales. Cada push, cada PR, cada fusión y cada borrado de ramas necesitaba una autorización explícita suya en el chat, y también paraba subidas cuando no lo veía claro.
- **Revisaba el resultado antes de aprobarlo:** los cambios, las pruebas ejecutadas en local y la CI.

**Datos a 15/12:** 26 PR abiertos (21 fusionados; los #86 a #90 entraron a través del #99). 55 commits en `main` según GitHub (firma como «David», «davidortega75» y «David Ortega»). Fusionó 16 PR de otros miembros y de Dependabot (12 de Dependabot).

### 6.4 Jing Li

**Rol:** Equipo de Desarrollo.

- **Sprint 1 (01–03/10):**
  - PR #1 y #2: estructura del repositorio, proceso Scrum, Product Backlog, historias de usuario y esqueleto de Spring Boot.
  - Las 12 iteraciones del Sprint 1 (PR #3, #9, #11, #12, #13, #16, #17, #18, #19, #21, #22 y #30), con el código de las historias del MVP.
  - Otros PR de esos días: partidos y equipos reales (#4, #5), aspecto de la web y escudos (#6, #7, #8, #20), más deportes y buscador (#10), equipos por deporte (#14), túnel de Cloudflare (#15), publicación en Render (#23) y roles (#33).
- **Sprint 2:**
  - PR #70 (06/10): criterios de aceptación de todas las historias y corrección de los 34 fallos de la revisión (issues #34 a #67).
  - PR #71 (wiki), #72 (HU-17, recuperar la contraseña) y #76 (16/10: plan de riesgos en la wiki y Carlos Jurado como Scrum Master).
  - PR #79 a #83 (19–20/10): nombre Better, presentación del estado del proyecto, UML y guía del proyecto, y estimación de cada historia.
- **Sprint 3:**
  - PR #84 (22/10): HU-54 (nombres ofensivos, issue #75) y actas de los Sprints 1 a 3 según el calendario real.
  - PR #95 (01/11): nueva versión del plan de gestión de riesgos (RSGR). La planificación asignaba esta tarea (#73) a Carlos Jurado y a Jing Li.
  - PR #96 (presentación del Sprint 3), #97 (historias de los PR de David) y #98 (planificación del Sprint 3).
- **Sprint 4:**
  - PR #102 a #105 (15/11): HU-85, hoy requisito no funcional RNF-01, y arreglo del despliegue en Render.
  - PR #106 (16/11): HU-76, HU-77, HU-78 a HU-80 y HU-84 (riesgo de la casa, correo de premio, quiniela y ranking por tipo de juego).
  - PR #107 y #109: historias del Sprint 4 en `historias-de-usuario.md` y presentaciones del Sprint 4 (`Better_Sprint_4` y `presentacion4.pdf`).
  - PR #113 (17/11): HU-86 a HU-92 y HU-94 a HU-96 (y la que hoy es HU-114). Antes las había subido en el #108 y las quitó en el #112.
- **Sprint 5:**
  - Acta del Sprint 5 (PR #117 y #118) y datos del repositorio en ella.
  - Accesibilidad: HU-97 a HU-101 (PR #119 y #120).
  - Cash-out de las apuestas simples (HU-75, PR #153) y ajustes de los bloqueos de liga (PR #154).
  - Nueve depuraciones y dos optimizaciones (PR #123, #124, #126, #160, #161, #168 y #169).
  - Calidad y CI: JaCoCo (#121), pruebas de mutación, SpotBugs, pruebas en el navegador y Dependabot (#142), número de consultas (#158).
  - Seguridad, operación y mantenimiento (#150, #151, #152, #156, #157, #159), datos de demostración (#122) y estilo (#115, #116).
  - Documentación: HU-114 (#130), estados y trazabilidad (#155, #163).
  - Revisión técnica interna del 28/11 (15 defectos), según el README de `docs/RTFs/`.
  - Compromisos de la RTF del 27/11 y defectos de la revisión interna (PR #171 a #175 y #177).
- **Cierre (07/12–08/12):** PR #203 y #204 (historias duplicadas, riesgos, acta de GoodReads y guía del 4/12). Se fusionaron sin revisión y se revirtieron en el #205. El #206 los volvió a aplicar con los cambios que pidió el Scrum Master, y el #207 añadió esta memoria. Los dos los revisó y fusionó David Ortega el 08/12, ya con `main` protegida.

**Datos a 15/12:** 95 PR abiertos (92 fusionados). 172 commits en `main` según GitHub. Fusionó 2 PR de otros miembros (#176 y #201).

*Pendiente: que Jing Li lo revise y lo complete.*

### 6.5 Carlos Jurado

**Rol:** Scrum Master desde el 16/10 (issue #28, PR #76) y Equipo de Desarrollo.

- **Sprint 1:**
    - 04/10 Puesta en funcionamiento de la wiki.
    - 04/10 Redacción del acta del primer Sprint (no constan commits porque fue antes de enlazar el repositorio de la wiki con el main).
- **Sprint 2:**
  - 14/10: mensaje de `ResultadoNoValidoException` y `DescripcionProyecto.md`.
  - 16/10: columna de prioridad (1 a 5) en las historias de usuario. El acta del Sprint 2 se lo atribuye.
  - 19/10: nivel de riesgo de HU-29 y HU-45.
- **Sprint 3:**
  - 26/10: cambios en `historias-de-usuario.md` y `trazabilidad.md`, en el acta del Sprint 1 (nota y aclaraciones sobre el desfase de información) y en la retrospectiva del Sprint 2 para integrar los comentarios sobre el uso de la IA.
  - 26/10: fusionó el PR #85.
  - 01/11: acta del Sprint 3 y prioridad de HU-33. Además junto con Jing Li se actualiza la Gestión de Riesgos para adecuarse al modelo explicado en clase.
  - La planificación del Sprint 3 le asignó el plan de riesgos (#73, con Jing Li), quitar la documentación con erratas (#91) y rehacer el Sprint Backlog del Sprint 1 (#92).
- **Sprint 4:**
  - 03/11: reflexión sobre la metodología en la retrospectiva del Sprint 3.
  - 06/11: ficha de HU-54 y su enlace al issue #75 en el acta del Sprint 3.
  - 11/11: `TablaRiesgos.md`, tabla de evaluación de riesgos para llevar un registro actualizable de la evolución de los riesgos. Se borró el 27/11, tras las RTFs, para dejar un solo registro de riesgos debido a que se había quedado desactualizada.
  - 13/11: revisión y corrección de pequeñas erratas en las actas de los Sprints 2 y 3, redacción de la acta del Sprint 4 y revisión general y comentarios sobre historias de usuario.
- **Sprint 5:**
  - 20–22/11: acta del Sprint 5 (planificación, depuración, PR fusionados en desorden) y acciones de mejora en el acta del Sprint 4.
  - 20–21/11: fusionó los PR #114, #125, #132, #133 y #138. Causó un error que fue solucionado junto a David Ortega.
  - 23/11: ayuda a Jing Li con la ejecución de las depuraciones pertinentes
  - RTF a Renfe (26/11), con Carlos Martín-Salas.
  - 27/11: reunión con el grupo Taller para abordar su RTF y elaborar la correspondiente acta.
  - 27/11: corrección de errores menores señalados en la RTF, sobre las historias de usuario.
  - PR #176 (28/11): reunión e informe de la RTF del grupo GoodReads (PDF).
- **Cierre:**
  - 04/12: review y retrospectiva del Sprint 5 y estado de la RTF de Renfe en el README de `docs/RTFs/`.
  - PR #201 (04–07/12): acta de la RTF de Renfe.
  - 07/12 Redacción de la nueva Gestión de Riesgos actualizada (Más riesgos, actualizada, registro de los riesgos que se cumplieron, plan RSGR para riesgos altos ...) junto a Jing Li.
  - 07/12: carpetas de `docs/RTFs/` por grupo, informe completo del grupo Taller (PR #202) y acta del Sprint 5.
  - Además se le atribuyen las revisiones de la documentación durante todos los Sprints y en el Sprint final.

**Datos a 15/12:** 8 PR abiertos (los 8 fusionados). 106 commits en `main` según GitHub. Fusionó 6 PR de otros miembros.

