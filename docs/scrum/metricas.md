# Métricas del proyecto

Puntos de historia de cada sprint, sacados de las [actas de los sprints](sprints/). Las gráficas se generan con `python3 docs/scrum/graficas/generar.py`.

## Velocidad por sprint

| Sprint | Fechas | Puntos completados | Qué se hizo |
|---|---|---:|---|
| [1](sprints/sprint-1.md) | 19/09 – 3/10 | 214 | 44 historias, en 12 iteraciones el 1 y el 2 de octubre (detalle abajo) |
| [2](sprints/sprint-2.md) | 3/10 – 17/10 | 5 | HU-17, recuperar la contraseña. El resto del sprint fue trabajo sin puntos: 34 fallos corregidos, criterios de aceptación, prioridades, wiki y gestión de riesgos |
| [3](sprints/sprint-3.md) | 21/10 – 3/11 | 2 | HU-54, nombres ofensivos (22/10). El objetivo del sprint fue entender el código que ya había: comentarlo, resumirlo y revisarlo, trabajo sin puntos |
| [4](sprints/sprint-4.md) | 4/11 – 17/11 | 65 | HU-63 a HU-73 (predicciones y cripto, 06/11), HU-76 a HU-80 y HU-84 (16/11): 62 puntos de historias, más los 3 del requisito no funcional RNF-01 (15/11) |
| [5](sprints/sprint-5.md) | 18/11 – 1/12 | 135 | 37 historias integradas, en tres grupos (tabla de abajo): 24 nuevas (79 puntos), 8 de David reservadas desde el Sprint 3 (31) y 5 reservadas desde el Sprint 4 (25). Las del Sprint 3 y el 4 se programaron entonces, pero cuentan aquí porque fue cuando entraron en `main` con sus pruebas (Definition of Done) |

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

## Sprint 5: de dónde salen sus 135 puntos

| Grupo | Historias | Puntos |
|---|---|---:|
| Planificadas en el Sprint Backlog | HU-86 a HU-92, HU-94 a HU-101 y HU-114 (16) | 49 |
| Adelantadas del Sprint 6 al saber que el 5 sería el último | HU-105 a HU-107, HU-111 a HU-113, HU-115 y HU-116 (8) | 30 |
| De David, reservadas desde el Sprint 3 | HU-55 a HU-62 (8) | 31 |
| Reservadas desde el Sprint 4 | HU-74, HU-75 y HU-81 a HU-83 (5) | 25 |
| **Total** | **37** | **135** |

Las 13 de los Sprints 3 y 4 estaban en el objetivo del Sprint 5 («terminar con las HU de las ampliaciones anteriores»): el alcance planificado era de 29 historias y 105 puntos. Cada ficha conserva el sprint en el que se programó, y el estado dice cuándo se integró.

## Burndown del Sprint 5

![Burndown del Sprint 5: puntos pendientes al acabar cada día frente al ritmo ideal](graficas/burndown-sprint-5.svg)

| Día | 18/11 | 19/11 | 20/11 | 21/11 | 22/11 | 23/11 a 01/12 |
|---|---:|---:|---:|---:|---:|---:|
| Puntos de las historias del sprint | 105 | 105 | 129 | 129 | 135 | 135 |
| Integrados en `main` | 34 | 49 | 73 | 129 | 135 | 135 |
| **Pendientes** | **71** | **56** | **56** | **0** | **0** | **0** |

- Los datos salen de la fecha en que se fusionó el pull request de cada historia, no de una tabla rellenada en las dailies, que no se llevó.
- El 17/11, un día antes de empezar, ya se habían integrado 34 puntos (#113, HU-86 a HU-96 y HU-114). El 19/11 entró la accesibilidad (15 puntos).
- El 20/11 se integraron las 6 historias de bloqueos y ligas públicas adelantadas del Sprint 6 (24 puntos): el alcance sube de 105 a 129.
- El 21/11 entraron las 13 historias de los Sprints 3 y 4 (56 puntos: movimientos, casino, anuncios, baccarat, cash-out y liga fantasy).
- El 22/11 entraron HU-115 y HU-116 (6 puntos), que tampoco estaban planificadas: el alcance final es de 135. Desde entonces el sprint fue depuración, revisiones y documentación, trabajo sin puntos.
- HU-105 a HU-107 y HU-111 a HU-113 se estimaron el 30/11, después de integrarlas, y HU-102 a HU-104 y HU-108 a HU-110 se descartaron el 07/12 por duplicadas, así que no cuentan.
- **Lectura:** el burndown cae de golpe en vez de seguir la línea ideal porque las historias se integraron en bloques grandes y no una a una. Es la misma señal que el defecto B-03 de la revisión interna (pull requests muy grandes).
- Para un sprint siguiente: apuntar en cada daily los puntos pendientes, en el acta del sprint, con esta tabla.

## Reflexión sobre las estimaciones

> *Texto redactado por la IA (Claude) a partir de las actas, los commits y la teoría (tema 9); el equipo puede personalizarlo.*

### Cómo empezamos

En el Sprint 1 no estimamos de verdad. Pusimos puntos de historia (Fibonacci) a cada iteración, pero las doce iteraciones las hizo la misma persona con IA en dos días (1 y 2 de octubre): 214 puntos y 44 historias. Esos puntos no medían el esfuerzo del equipo, solo lo que la IA sacaba en una tarde, y la velocidad que salió no servía para planificar nada (ver [arriba](#velocidad-por-sprint)). Además, el resto del equipo no supo hasta el 6/10, más o menos, todo lo que ya estaba hecho. La retrospectiva del [Sprint 1](sprints/sprint-1.md) dice que la planificación «se quedó corta», cuando lo que pasó de verdad es que no estimamos.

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
2. **No cerramos el ciclo estimación → planificación → seguimiento.** En el Sprint 2 nos propusimos apuntar las horas reales y compararlas con las estimadas, y no lo hicimos ni en el Sprint 2 ni en el 3. La primera comparación real es la del [Sprint 4](sprints/sprint-4.md): 35,3 h reales frente a 32 h estimadas. Sin datos reales no se puede volver a estimar, así que nuestra «información histórica» es casi toda de referencia y no nuestra.
3. **El total parecía bueno, pero las filas fallaban mucho.** El 10 % de desviación del Sprint 4 parece un acierto, pero sale de errores que se compensan: el grafo del equipo llevó 5,5 h frente a 1 h estimada, y HU-85 llevó 0,2 h frente a 3 h. Estimamos bien la programación con IA, que ya conocíamos, y mal lo nuevo: las herramientas, el despliegue y la coordinación.
4. **No comparamos los métodos entre sí.** La teoría pide estimar por dos o tres métodos y aceptar el resultado solo si la diferencia está dentro del 20 %. Nuestro modelo da unas 1.100 h sin IA, unos 6,3 meses-persona, y COCOMO da 42 meses-persona. Es una diferencia enorme, y en vez de preguntarnos si el ámbito o la productividad estaban mal, despachamos COCOMO como «techo».
5. **No hicimos Planning Poker con todo el equipo.** Quedó como acción de mejora en el Sprint 1 y no se cumplió en el Sprint 2. La mayoría de las estimaciones las calculó un script o una persona sola, así que no reflejan la opinión del equipo, que es justo lo que aporta estimar en puntos.
6. **El coste de la IA está incompleto.** Medirlo fue una buena idea, pero sale de una sola sesión, deja fuera la documentación y las presentaciones, y usa precios de la API aunque pagamos una suscripción fija.

### Qué haríamos desde el principio

- Estimar en puntos entre todos (Planning Poker) **antes** de empezar cada sprint, y comprometer solo lo que quepa en las horas del equipo.
- Apuntar las horas reales de cada tarea al cerrarla, aunque sea de forma aproximada, para tener datos propios desde el Sprint 1.
- Estimar aparte lo que es nuevo para nosotros (herramientas, despliegue, aprender Spring) con tres valores, porque es donde más nos equivocamos.
- Contrastar dos métodos (puntos frente a descomposición por tareas) y revisar el ámbito si se separan más de un 20 %.
- Medir la IA desde el primer día como un recurso más: horas de dirigir y revisar, y coste.

La lección principal es que con IA el trabajo deja de ser escribir código y pasa a ser leerlo, revisarlo y coordinarse. Eso es lo que había que estimar desde el principio, y lo descubrimos a mitad del proyecto.
