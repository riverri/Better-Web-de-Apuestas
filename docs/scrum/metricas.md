# Métricas del proyecto

Puntos de historia de cada sprint, sacados de las [actas de los sprints](sprints/), con el burndown de los Sprints 4 y 5, las horas reales frente a las estimadas, la cobertura de las pruebas y el contraste de la estimación con un segundo método. Las gráficas se generan con `python3 docs/scrum/graficas/generar.py`.

## Prólogo (Sprint 0):
En lo que podríamos considerar Sprint 0, en la primera presentación (pitch de la idea de proyecto de web de apuestas al Product Owner), realizamos una estimación de los Sprints a partir de la idea inicial que tuvimos del proyecto. Dividimos todo en secciones, que eran las partes que iba a tener nuestra aplicación, en base a lo que habíamos ideado y la estructura que queríamos que tuviera. Organizamos lo que dijimos que iban a ser más o menos las historias de usuario y las repartimos en bloques.
Sin embargo, al buscar tener el MVP lo antes posible, se descuadraron estas estimaciones y vimos que lo que habíamos hecho carecía de sentido. Por lo tanto, la presentación inicial "Sprint 0", quedó obsoleta y hubo que reorganizarse para tratar de realizar el Scrum.

## Velocidad por sprint

| Sprint | Fechas | Puntos completados | Qué se hizo |
|---|---|---:|---|
| [1](sprints/sprint-1.md) | 19/09 – 3/10 | 214 | 44 historias, en 12 iteraciones el 1 y el 2 de octubre (detalle abajo) |
| [2](sprints/sprint-2.md) | 3/10 – 17/10 | 5 | HU-17, recuperar la contraseña. El resto del sprint fue trabajo sin puntos: 34 fallos corregidos, criterios de aceptación, prioridades, wiki y gestión de riesgos |
| [3](sprints/sprint-3.md) | 21/10 – 3/11 | 33 | HU-54, nombres ofensivos (22/10, 2 puntos), y HU-55 a HU-62 (movimientos, casino y anuncios, 31 puntos), que David programó el 23 y el 24/10 en una rama (#86 a #90) y entraron en `main` el 21/11. El objetivo del sprint fue entender el código que ya había: comentarlo, resumirlo y revisarlo, trabajo sin puntos |
| [4](sprints/sprint-4.md) | 4/11 – 17/11 | 90 | HU-63 a HU-73 (predicciones y cripto, 06/11), HU-76 a HU-80 y HU-84 (16/11): 62 puntos de historias, más los 3 del requisito no funcional RNF-01 (15/11). Además, 25 puntos de HU-74 (baccarat), HU-75 (cash-out) y HU-81 a HU-83 (liga fantasy), programadas en ramas en este sprint y en `main` el 21/11 |
| [5](sprints/sprint-5.md) | 18/11 – 1/12 | 79 | 24 historias: las 16 planificadas (HU-86 a HU-92, HU-94 a HU-101 y HU-114) y 8 adelantadas del Sprint 6 al saber que el 5 sería el último (HU-105 a HU-107, HU-111 a HU-113, HU-115 y HU-116). HU-105 a HU-107 y HU-111 a HU-113 se estimaron el 30/11, después de integrarlas |

- La mayor parte del código se escribió en el Sprint 1 con ayuda de IA, en dos días. Por eso **estas velocidades no sirven para planificar** los siguientes sprints: no dicen cuánto trabajo cabe en un sprint del equipo.
- Desde el Sprint 3 se planifica con la estimación en horas de cada historia ([historias de usuario](../requisitos/historias-de-usuario.md#estimación)) y las horas que cada persona puede dedicar.
- En el Sprint 2 los fallos y la documentación no tienen puntos porque no son historias de usuario. Se pueden ver en su acta.

## Iteraciones del Sprint 1

![Velocidad por iteración del Sprint 1: puntos comprometidos y completados](graficas/velocidad.svg)

| Iteración | Comprometidos | Completados | Nota |
|---:|---:|---:|---|
| [1](sprints/iteraciones/iteracion-01.md) | 23 | 23 | |
| [2](sprints/iteraciones/iteracion-02.md) | 21 | 33 | 12 puntos añadidos durante la iteración (búsqueda, cancelar, ranking por saldo, más deportes, escudos) |
| [3](sprints/iteraciones/iteracion-03.md) | 24 | 24 | |
| [4](sprints/iteraciones/iteracion-04.md) | 18 | 18 | |
| [5](sprints/iteraciones/iteracion-05.md) | 13 | 16 | 3 puntos añadidos: migraciones con Flyway por el error 500 del ranking |
| [6](sprints/iteraciones/iteracion-06.md) | 18 | 18 | |
| [7](sprints/iteraciones/iteracion-07.md) | 16 | 16 | |
| [8](sprints/iteraciones/iteracion-08.md) | 12 | 12 | |
| [9](sprints/iteraciones/iteracion-09.md) | 12 | 16 | 4 puntos añadidos: interruptor del juego responsable en Gestión y rediseño visual |
| [10](sprints/iteraciones/iteracion-10.md) | 11 | 11 | |
| [11](sprints/iteraciones/iteracion-11.md) | 17 | 17 | |
| [12](sprints/iteraciones/iteracion-12.md) | 10 | 10 | Trazabilidad, servidor con PostgreSQL y tablero |
| **Total** | **195** | **214** | Media de 17,8 puntos por iteración |

- **Comprometidos:** puntos de las historias elegidas al planificar la iteración.
- **Completados:** todo lo terminado al cerrar la iteración, incluido lo que se añadió durante ella. HU-36 (3 puntos), que en la iteración 2 quedó a medias (ranking solo por saldo), está contada en esa iteración.
- Los 214 puntos son más que los 189 de las historias hechas ([estimación](../requisitos/historias-de-usuario.md#estimación)) porque aquí también cuentan trabajos que no son historias: escudos, Flyway, el rediseño o las tareas de la iteración 12.

## Progreso acumulado del Sprint 1 (burnup)

![Puntos completados acumulados tras cada iteración del Sprint 1](graficas/progreso.svg)

| Tras la iteración | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 | 12 |
|---|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|---:|
| Puntos acumulados | 23 | 56 | 80 | 98 | 114 | 132 | 148 | 160 | 176 | 187 | 204 | 214 |

- El **MVP** quedó completo en la iteración 4, con 98 puntos.
- De la iteración 5 en adelante se hicieron historias *Should* y *Could*: la API, las apuestas a largo plazo, las estadísticas de equipos, los avisos, la gestión de la cuenta, el juego responsable, las plantillas, las ligas privadas y los nuevos tipos de apuesta.

## Historias programadas en ramas

Cada historia cuenta en el sprint en el que se programó, aunque entrara en `main` después:

| Historias | Programadas | En `main` | Puntos | Sprint en el que cuentan |
|---|---|---|---:|---|
| HU-55 a HU-62 (movimientos, casino y anuncios), de David | 23 y 24/10, en la rama de los PR #86 a #90 | 21/11 (#125 y #131) | 31 | 3 |
| HU-74 (baccarat) y HU-81 a HU-83 (liga fantasy), de David | 05 y 06/11, en ramas | 21/11 (#133 y #140) | 17 | 4 |
| HU-75 (cash-out) | 16/11 (#108, que se quitó de `main` el 17/11) | 20 y 21/11 | 8 | 4 |

Estaban en el objetivo del Sprint 5 («terminar con las HU de las ampliaciones anteriores»): en ese sprint se integraron en `main`, pero sus puntos cuentan en los Sprints 3 y 4.

## Burndown del Sprint 4

![Burndown del Sprint 4: puntos pendientes al acabar cada día frente al ritmo ideal](graficas/burndown-sprint-4.svg)

| Día | 04/11 | 05/11 | 06/11 a 14/11 | 15/11 | 16/11 | 17/11 |
|---|---:|---:|---:|---:|---:|---:|
| Puntos de las historias del sprint | 40 | 57 | 57 | 60 | 90 | 90 |
| Integrados en `main` | 0 | 0 | 40 | 43 | 73 | 65 |
| **Pendientes** | **40** | **57** | **17** | **17** | **17** | **25** |

- Se ha reconstruido el 16/12 con el mismo método que el del Sprint 5: la fecha en que se fusionó en `main` el pull request de cada historia (`git log --first-parent` y GitHub). En las dailies no se apuntaron los puntos pendientes.
- **Alcance planificado, 40 puntos:** HU-63 a HU-73, el desarrollo que fija el Sprint Goal del [acta](sprints/sprint-4.md). Entraron en `main` el 06/11 con el #99, que el propio PR describe como integrado sin esperar a la aprobación del Product Owner ni a la revisión de otro miembro.
- **Alcance añadido durante el sprint, 50 puntos:**
  - 05/11: David programa en ramas HU-74 (baccarat) y HU-81 a HU-83 (liga fantasy), 17 puntos (commits `2f303fb` y `854fd69`). No entraron en `main` hasta el 21/11 (#133 y #140).
  - 15/11: HU-85, hoy requisito no funcional RNF-01, 3 puntos (#102).
  - 16/11: HU-76 a HU-80 y HU-84, 22 puntos (#106), y HU-75 (cash-out), 8 puntos (#108).
- **El 17/11 los pendientes suben de 17 a 25:** el #112 quitó de `main` lo que había metido el #108, y con ello HU-75, que volvió el 20 y el 21/11. El #108 también traía HU-86 a HU-96, que cuentan en el Sprint 5 (volvieron con el #113).
- No cuentan HU-55 a HU-62, del Sprint 3: el #99 las metió en `main` el 06/11 y se quitaron el mismo día (#100) y el 13/11 (#101).
- **Lectura:** el sprint no llega a cero. Acaba con 65 de los 90 puntos en `main`; los otros 25 son las historias programadas en ramas de la [tabla de arriba](#historias-programadas-en-ramas). Lo planificado se integró de una vez el tercer día, y el alcance pasó de 40 a 90 puntos; el acta no recoge cuándo se decidió ampliarlo.
- **Límite:** la fecha en que una historia programada en una rama entra en el alcance es la de sus commits, no la de una decisión del equipo que esté registrada.

## Burndown del Sprint 5

![Burndown del Sprint 5: puntos pendientes al acabar cada día frente al ritmo ideal](graficas/burndown-sprint-5.svg)

| Día | 18/11 | 19/11 | 20/11 | 21/11 | 22/11 | 23/11 a 01/12 |
|---|---:|---:|---:|---:|---:|---:|
| Puntos de las historias del sprint | 49 | 49 | 73 | 73 | 79 | 79 |
| Integrados en `main` | 34 | 49 | 73 | 73 | 79 | 79 |
| **Pendientes** | **15** | **0** | **0** | **0** | **0** | **0** |

- Los datos salen de la fecha en que se fusionó el pull request de cada historia, no de una tabla rellenada en las dailies, que no se llevó.
- El alcance planificado eran las 16 historias del Sprint Backlog (49 puntos). El 17/11, un día antes de empezar, ya se habían integrado 34 (#113, HU-86 a HU-96 y HU-114), y el 19/11 entró la accesibilidad (15).
- El 20/11 se integraron las 6 historias de bloqueos y ligas públicas adelantadas del Sprint 6 (24 puntos), y el 22/11, HU-115 y HU-116 (6 puntos): el alcance final es de 79. Desde entonces el sprint fue depuración, revisiones y documentación, trabajo sin puntos.
- No cuentan las historias de los Sprints 3 y 4 que entraron en `main` el 21/11 (tabla de arriba), ni HU-102 a HU-104 y HU-108 a HU-110, descartadas el 07/12 por duplicadas.
- **Lectura:** el burndown cae de golpe porque casi todo se integró antes de empezar o en los primeros días, en bloques grandes y no historia a historia. Es la misma señal que el defecto B-03 de la revisión interna (pull requests muy grandes).
- Para un sprint siguiente: apuntar en cada daily los puntos pendientes, en el acta del sprint, con esta tabla.

## Horas reales frente a estimadas

Solo con las horas que están apuntadas en las [actas de los sprints](sprints/). Lo que no se apuntó figura como no registrado.

| Sprint | Horas estimadas | Horas reales | Desviación | Qué cubre |
|---|---:|---:|---:|---|
| [1](sprints/sprint-1.md) y [2](sprints/sprint-2.md) | — | — | — | Se planificó en puntos; las actas no tienen horas |
| [3](sprints/sprint-3.md) | 20 | no registradas | — | Tareas del sprint, estimadas en horas por primera vez |
| [4](sprints/sprint-4.md) | 32 | 35,3 | +10 % | Las nueve filas del Sprint Backlog (historias y tareas) |
| [5](sprints/sprint-5.md) | 82,6 (solo historias) | 24, solo en diez historias | −32 % en esas diez | 47,1 h estimadas de las 16 historias planificadas, sin horas reales, y 35,5 h de las diez que sí las tienen |

**Sprint 4.** Las horas reales se apuntaron durante el sprint (commit `36be368`, 13/11); las de las dos últimas filas salen de las horas de Git. Tres de las nueve filas aciertan y otras tres se desvían más de un 50 %: integrar las ramas (2 h frente a 1 h), el grafo del equipo (5,5 h frente a 1 h) y HU-85 (0,2 h frente a 3 h). El total cuadra porque los errores se compensan.

**Sprint 5.** Las diez historias con horas reales son HU-51, HU-75, HU-105 a HU-107, HU-111 a HU-113, HU-115 y HU-116. Sus horas, estimadas y reales, se apuntaron en el acta el 15/12 (#226), dos semanas después de cerrar el sprint. En HU-51 y HU-75 son las horas de corregirlas y ampliarlas en este sprint, no las de la historia entera.

| Historia | Estimadas con el modelo ([ficha](../requisitos/historias-de-usuario.md#resumen)) | Estimadas en el acta | Reales |
|---|---:|---:|---:|
| HU-51 | 4,9 | 5 | 2 |
| HU-75 | 7,6 | 5,5 | 1,5 |
| HU-105 | 4,8 | 4 | 0,5 |
| HU-106 | 4,8 | 4 | 0,5 |
| HU-107 | 4,8 | 5 | 1 |
| HU-111 | 2,9 | 2 | 2 |
| HU-112 | 2,9 | 2 | 3 |
| HU-113 | 2,9 | 3 | 2 |
| HU-115 | 2,9 | 2 | 1,5 |
| HU-116 | 2,9 | 3 | 10 |
| **Total** | **41,4** | **35,5** | **24** |

- Ocho de las diez historias llevaron lo estimado en el acta o menos. Se pasaron HU-112 (3 h frente a 2 h) y HU-116, cambiar el correo (10 h frente a 3 h). Sin HU-116, las otras nueve suman 14 h reales frente a 32,5 h estimadas.
- El acta tiene además cuatro tareas de revisión con horas (la revisión del #128, el arreglo #138, la incidencia I-01 y la RTF al Planificador): 8,5 h reales frente a 14,4 h estimadas, tal como figuran en ella. No entran en los totales de arriba, que son solo de historias.
- Las depuraciones, las optimizaciones y la documentación del Sprint 5 no tienen horas estimadas ni reales.
- **Lectura:** con horas reales en 9 tareas del Sprint 4 y en 10 historias del Sprint 5, la comparación no sirve para recalibrar el modelo. En lo medido, la mayoría de las filas llevan lo estimado o menos, y la desviación se concentra en unas pocas: el grafo del equipo en el Sprint 4 y HU-116 en el 5.

## Cobertura de las pruebas (JaCoCo)

`./mvnw verify` mide la cobertura con JaCoCo y falla si baja del 90 % de las líneas o del 75 % de las ramas ([decisión 0004](../decisiones/0004-umbrales-de-calidad-en-la-ci.md)); la CI lo ejecuta en cada pull request.

| Medición | Commit | Pruebas | Líneas | Ramas | Instrucciones | Fuente |
|---|---|---:|---:|---:|---:|---|
| 22/11 | no consta | no consta | 93,9 % | 82,0 % | 94,5 % | [Pruebas y calidad](../wiki/Pruebas-y-calidad.md#cobertura) |
| 07/12 | `809ac11` | 783 | 92,2 % (7.529 de 8.170) | 79,3 % (2.663 de 3.358) | 92,9 % (42.077 de 45.301) | [Memoria, apartado 4.6](../memoria/memoria.md#46-recuento-de-pruebas-y-resultados-por-fecha) |
| 16/12 | `724176a` | 794 | **92,2 %** (7.535 de 8.170) | **79,5 %** (2.671 de 3.358) | 92,9 % (42.104 de 45.301) | `./mvnw -q verify` en local, `target/site/jacoco/jacoco.csv` |

- La medición del 16/12 se hizo para este documento sobre el código de `main` (`724176a`): las 794 pruebas pasan, sin fallos, errores ni omitidas.
- La cobertura es la del código de la aplicación (`src/main/java`). Está por encima de los dos mínimos de la CI, con 2,2 puntos de margen en líneas y 4,5 en ramas.
- Ha bajado 1,7 puntos en líneas y 2,5 en ramas desde el 22/11. La causa no se ha analizado.
- Los paquetes con menos cobertura el 16/12 son `usuarios` (84,8 % de líneas y 68,1 % de ramas), `gestion` (86,8 % y 71,4 %), `mercados` (88,7 % y 63,8 %) y `prediccion` (89,5 % y 73,9 %).

## Contraste de la estimación con un segundo método

La teoría pide estimar por al menos dos métodos y aceptar el resultado si se separan menos de un 20 %. Durante el proyecto no se hizo (punto 4 de la [reflexión](#qué-hicimos-mal-sabiendo-lo-que-sabemos-ahora)). Este contraste se ha hecho el 16/12, al cerrar, con datos que ya estaban en el repositorio. No se han contado puntos de función: habría que identificar ahora las entradas, salidas, consultas y ficheros de cada historia, y nadie lo hizo durante el proyecto.

**1. Tamaño: puntos de historia frente a líneas medidas.** El modelo supone 82 líneas por punto, calibradas con el Sprint 1. Se compara con las líneas que añadió de verdad cada pull request de historias de la ampliación.

| Pull request | Historias | Puntos | Líneas estimadas | Líneas añadidas | Diferencia |
|---|---|---:|---:|---:|---:|
| #99 (06/11) | HU-55 a HU-73 | 71 | 5.822 | 6.987 | +20 % |
| #106 (16/11) | HU-76 a HU-80 y HU-84 | 22 | 1.804 | 1.984 | +10 % |
| #113 (17/11) | HU-86 a HU-92, HU-94 a HU-96 y HU-114 | 34 | 2.788 | 2.935 | +5 % |
| #120 (19/11) | HU-97 a HU-101 (accesibilidad) | 15 | 1.230 | 356 | −71 % |
| #133 (21/11) | HU-81 a HU-83 | 12 | 984 | 917 | −7 % |
| #140 (21/11) | HU-74 | 5 | 410 | 351 | −14 % |
| **Total** | 45 historias | **159** | **13.038** | **13.530** | **+4 %** |

- **Cómo se han contado:** líneas añadidas en `src/` (código, pruebas, vistas y migraciones) por el commit de fusión respecto a su primer padre, sin las líneas en blanco ni las que empiezan por una marca de comentario (`git diff -U0 <fusión>^1 <fusión> -- src`). Es un criterio parecido al de las 15.103 líneas con las que se calibró el modelo, que tampoco cuentan comentarios ni líneas en blanco.
- **Resultado:** el total se separa un 4 %, y cinco de los seis PR quedan dentro del 20 % (el #99, justo en el límite; además de las historias trae los arreglos de la revisión de código del 5/11). La accesibilidad queda muy lejos: sus 15 puntos son 356 líneas repartidas en 32 archivos de `src/`, así que la relación de 82 líneas por punto no vale para historias que retocan muchas pantallas sin añadir código nuevo.
- **Límite:** no es una predicción comprobada. Los puntos de parte de estas historias se pusieron con el código ya escrito (las fichas de HU-55 a HU-73 se escribieron el 03/11, commit `7bcb022`, a partir de los PR #86 a #90, abiertos el 24/10), así que la coincidencia dice que puntos y líneas son coherentes entre sí, no que el tamaño se acertara de antemano.

**2. Esfuerzo: horas del modelo frente a horas estimadas a mano y horas reales.** Las diez historias del Sprint 5 con horas reales tienen dos estimaciones independientes: la del modelo (puntos → líneas → horas con IA, en su ficha) y la que el equipo apuntó en el acta ([tabla de arriba](#horas-reales-frente-a-estimadas)).

| | Modelo (fichas) | Acta | Reales |
|---|---:|---:|---:|
| Horas de las diez historias | 41,4 | 35,5 | 24 |
| Las reales respecto a la estimación | −42 % | −32 % | |

- Los dos métodos se separan un 14 % (35,5 h frente a 41,4 h), dentro del 20 %: se confirman entre sí.
- Los dos quedan por encima de lo real: que dos métodos coincidan no garantiza que acierten.
- La estimación del acta y las horas reales se apuntaron a la vez, el 15/12, con el trabajo ya hecho, así que tampoco es una estimación previa.

**3. Modelo frente a COCOMO.** Es la única comprobación que se hizo durante el proyecto (20/10) y no se resolvió: unas 1.100 h sin IA del modelo frente a los 42 meses-persona de COCOMO básico ([estimación](../requisitos/historias-de-usuario.md#2-horas-sin-ia)). Sigue sin explicar.

## Reflexión sobre las estimaciones

### Cómo empezamos

En el "Sprint 0" no estimamos de verdad. Toda la planificación quedó obsoleta. Pusimos puntos de historia (Fibonacci) a cada iteración, pero las doce iteraciones las hizo la misma persona con IA en dos días en el Sprint 1 (1 y 2 de octubre): 214 puntos y 44 historias. Esos puntos no medían el esfuerzo del equipo, solo lo que la IA sacaba en una tarde, y la velocidad que salió no servía para planificar nada (ver [arriba](#velocidad-por-sprint)). Además, el resto del equipo no supo hasta el 6/10, más o menos, todo lo que ya estaba hecho. La retrospectiva del [Sprint 1](sprints/sprint-1.md) dice que la planificación «se quedó corta», cuando lo que pasó de verdad es que no estimamos.

### El punto de inflexión

En la presentación en clase, el profesor nos dijo que las historias no tenían estimación de coste ni prioridades. Lo apuntamos como objetivo del [Sprint 2](sprints/sprint-2.md) («lo que nos comentó el profe en la presentación»):

- **16/10:** se añadió la prioridad del 1 al 5 a cada historia.
- **20/10:** se cambió la forma de estimar. Primero, puntos más horas sin IA y con IA según un porcentaje fijo. El mismo día lo sustituimos por un [modelo con datos medidos](../requisitos/historias-de-usuario.md#estimación):
  - tamaño en puntos y en líneas de código (82 líneas por punto);
  - horas sin IA con tres valores PERT (25/15/8 líneas por hora), y COCOMO básico para comprobar;
  - horas con IA separadas en cuatro partes: dirigir a la IA, revisar el código, comprobar los criterios y corregir fallos;
  - coste de la IA en tokens y dólares, unos 11,8 $ por cada mil líneas.

Desde el Sprint 3 planificamos en horas y no con la velocidad.

### Qué hicimos mal, sabiendo lo que sabemos ahora

1. **Estimamos después de construir.** El modelo del 20/10 se calibró con el código que ya existía: las líneas se contaron, no se predijeron, y los puntos de las historias hechas se copiaron de las actas. La teoría dice que retrasar la estimación la hace más precisa, pero también que la estimación es la entrada de la planificación. Una estimación hecha cuando el trabajo ya está terminado no sirve para planificar.
2. **No cerramos el ciclo estimación → planificación → seguimiento.** En el Sprint 2 nos propusimos apuntar las horas reales y compararlas con las estimadas, y no lo hicimos ni en el Sprint 2 ni en el 3. La primera comparación real es la del [Sprint 4](sprints/sprint-4.md): 35,3 h reales frente a 32 h estimadas ([tabla](#horas-reales-frente-a-estimadas)). Sin datos reales no se puede volver a estimar, así que nuestra «información histórica» es casi toda de referencia y no nuestra.
3. **El total parecía bueno, pero las filas fallaban mucho.** El 10 % de desviación del Sprint 4 parece un acierto, pero sale de errores que se compensan: el grafo del equipo llevó 5,5 h frente a 1 h estimada, y HU-85 llevó 0,2 h frente a 3 h. Estimamos bien la programación con IA, que ya conocíamos, y mal lo nuevo: las herramientas, el despliegue y la coordinación.
4. **No comparamos los métodos entre sí.** La teoría pide estimar por dos o tres métodos y aceptar el resultado solo si la diferencia está dentro del 20 %. Nuestro modelo da unas 1.100 h sin IA, unos 6,3 meses-persona, y COCOMO da 42 meses-persona. Es una diferencia enorme, y en vez de preguntarnos si el ámbito o la productividad estaban mal, despachamos COCOMO como «techo». El contraste con un segundo método se hizo al cerrar el proyecto, el 16/12 ([arriba](#contraste-de-la-estimación-con-un-segundo-método)).
5. **No hicimos Planning Poker con todo el equipo.** Quedó como acción de mejora en el Sprint 1 y no se cumplió en el Sprint 2. La mayoría de las estimaciones las calculó un script o una persona sola, así que no reflejan la opinión del equipo, que es justo lo que aporta estimar en puntos.
6. **El coste de la IA está incompleto.** Medirlo fue una buena idea, pero sale de una sola sesión, deja fuera la documentación y las presentaciones, y usa precios de la API aunque pagamos una suscripción fija.
7. **En el Sprint 5 se estimó antes, pero casi no se apuntaron las horas reales.** Las 16 historias del Sprint Backlog llegaron al planning con su estimación (47,1 h con IA, de sus fichas), y de ninguna se apuntaron las horas reales. Solo las tienen otras diez historias, y se apuntaron el 15/12, con el sprint cerrado: 24 h reales frente a 35,5 h estimadas ([tabla](#horas-reales-frente-a-estimadas)). El Sprint 4 sigue siendo el único en el que las horas se apuntaron durante el sprint ([Sprint 5](sprints/sprint-5.md)). Seis de las historias adelantadas del Sprint 6 (HU-105 a HU-107 y HU-111 a HU-113) entraron sin estimar y se estimaron el 30/11, ya integradas.

### Qué haríamos desde el principio

- Estimar en puntos entre todos (Planning Poker) **antes** de empezar cada sprint, y comprometer solo lo que quepa en las horas del equipo.
- Apuntar las horas reales de cada tarea al cerrarla, aunque sea de forma aproximada, para tener datos propios desde el Sprint 1.
- Estimar aparte lo que es nuevo para nosotros (herramientas, despliegue, aprender Spring) con tres valores, porque es donde más nos equivocamos.
- Contrastar dos métodos (puntos frente a descomposición por tareas) y revisar el ámbito si se separan más de un 20 %.
- Medir la IA desde el primer día como un recurso más: horas de dirigir y revisar, y coste.

La lección principal es que con IA el trabajo deja de ser escribir código y pasa a ser leerlo, revisarlo y coordinarse. Eso es lo que había que estimar desde el principio, y lo descubrimos a mitad del proyecto.
