# RTF: Renfe

## 1. Datos de la revisión

| Campo | Información |
|---|---|
| **Proyecto** | Renfe |
| **Fecha** | 26/11/2026 |
| **Rama revisada** | `main` |
| **Equipo revisado** | Sergio Vázquez Fernández y Rodrigo Antequera Díaz |
| **Equipo revisor** | Carlos Jurado Holgado y Carlos Martín-Salas García |
| **Tipo de revisión** | Revisión técnica formal del cumplimiento del proceso Scrum y de sus productos de trabajo |
| **Duración** | No indicada en el acta original |
| **Secretaría** | Equipo revisor; el acta fue consolidada en este informe |

## 2. Objetivo y criterio de revisión

La revisión tuvo como objetivo comprobar si el proyecto mantiene una relación
coherente entre historias de usuario, Product Backlog, pruebas, riesgos,
trabajo del equipo y documentación de los Sprints 1–5. También se comprobó si
las reuniones y artefactos de Scrum dejan evidencia suficiente para inspeccionar
el progreso y adaptar el plan.

La revisión se estructuró como una RTF de producto: se identifican hallazgos
concretos, se separan los aspectos positivos de los problemas y cada problema se
convierte en una acción de seguimiento. Este enfoque es coherente con la
estructura habitual de una revisión técnica formal: indicar qué se revisó,
quién lo revisó, qué se encontró y qué decisión se adopta, acompañando el
informe de una lista de acciones. La referencia de proceso es la Guía Scrum
2020: el Sprint contiene el Planning, Daily Scrum, Review y Retrospective, y
los artefactos principales son Product Backlog, Sprint Backlog e Incremento.

## 3. Artefactos revisados

- Historias de usuario.
- Product Backlog, tablero Kanban o equivalente y diario de trabajo.
- Gestión de riesgos.
- Pruebas y documentación asociada.
- Organización y composición del equipo.
- Documentación de los Sprints 1, 2, 3, 4 y 5, incluyendo Planning, Review y
  Retrospective.

## 4. Lista de hallazgos

La gravedad se expresa como **alta**, cuando puede comprometer la trazabilidad,
la planificación o la inspección del trabajo, y **media**, cuando requiere una
mejora importante pero no impide continuar con el proyecto.

| ID | Área | Hallazgo | Impacto | Gravedad | Acción recomendada | Responsable |
|---|---|---|---|---|---|---|
| RNFE-01 | Historias de usuario | Las épicas no tienen una definición formal y se usan únicamente como encabezados que agrupan historias. | Se pierde la relación entre objetivo de producto, épica e historias dependientes. | Media | Definir cada épica con objetivo, alcance, valor, criterios de salida y relación explícita con sus historias hijas. | Equipo revisado |
| RNFE-02 | Historias de usuario | Se han expresado dependencias entre historias de usuario. | La planificación y el seguimiento se vuelven ambiguos: una historia no debería depender de otra historia para estar bien definida. | Media | Trasladar las dependencias técnicas o de orden al Product Backlog, a las funcionalidades técnicas o a una matriz de dependencias. | Equipo revisado |
| RNFE-03 | Historias de usuario | Algunas historias son demasiado grandes y deberían dividirse. | Aumenta el tamaño de los commits, dificulta la estimación y hace menos verificable el cumplimiento en un Sprint. | Alta | Dividir historias por valor entregable; convertir comportamientos independientes en historias separadas cuando tengan usuario, objetivo y criterios propios. | Equipo revisado |
| RNFE-04 | Historias de usuario | Hay expresiones generales como «pasos principales» y criterios ambiguos. | No se puede determinar de forma objetiva si una historia está terminada o solo parcialmente implementada. | Alta | Sustituir expresiones generales por resultados observables y criterios con condiciones verificables. Evitar estados como «parcialmente» sin indicar qué criterios se cumplen. | Equipo revisado |
| RNFE-05 | Historias de usuario | Algunas descripciones utilizan términos técnicos, por ejemplo «base de datos». | La historia deja de estar expresada desde el valor del usuario y condiciona prematuramente la solución. | Media | Mantener lenguaje de usuario en la historia y reservar la solución técnica para los criterios, tareas o funcionalidades técnicas. | Equipo revisado |
| RNFE-06 | Control de versiones | El trabajo no está distribuido de forma equilibrada. | Concentra conocimiento y riesgo en pocas personas y dificulta demostrar la contribución del equipo. | Alta | Repartir historias y tareas de forma explícita, registrar responsable y colaboración en el diario, y revisar la distribución en cada retrospectiva. | Equipo revisado |
| RNFE-07 | Control de versiones | Algunos commits son demasiado generales. | Se reduce la trazabilidad entre cambio, historia, revisión y prueba. | Media | Mantener, cuando sea posible, un commit o conjunto pequeño de commits por historia de usuario, con mensajes concretos y referencia a la historia. | Equipo revisado |
| RNFE-08 | Backlog | La tabla Kanban o equivalente no está completa ni actualizada. | El estado real del trabajo no es inspeccionable y el equipo no dispone de un flujo fiable. | Alta | Completar columnas, responsables, estados, fechas y criterios de entrada/salida; actualizarla durante el Sprint y no solo al final. | Product Owner y equipo |
| RNFE-09 | Backlog | El Product Backlog está incompleto como guía técnica: contiene historias, pero no transforma cada una en funcionalidades o tareas técnicas. | El equipo carece de una descomposición operativa para construir, probar y mantener el producto. | Alta | Añadir funcionalidades técnicas, tareas de implementación, pruebas y dependencias sin sustituir las historias de usuario ni mezclar solución con valor. | Product Owner y equipo |
| RNFE-10 | Gestión de riesgos | Persisten riesgos relacionados con la distribución del trabajo. | La concentración de trabajo puede provocar retrasos, dependencia de una persona y pérdida de conocimiento. | Alta | Añadir el riesgo al registro con probabilidad, impacto, responsable, disparador, mitigación y contingencia; revisarlo en cada Sprint. | Scrum Master y equipo |
| RNFE-11 | Gestión de riesgos | Las retrospectivas no tienen una sección específica para actualizar riesgos. | Las decisiones de mejora no se conectan con la evolución del riesgo del proyecto. | Media | Incorporar en cada retrospectiva un apartado «Riesgos»: riesgos nuevos, cambios de exposición, mitigaciones ejecutadas y acciones para el siguiente Sprint. | Scrum Master |
| RNFE-12 | Gestión de riesgos | La proporción entre riesgos altos y bajos está descompensada. | El registro puede estar sobrerrepresentando riesgos graves y ocultar problemas frecuentes de menor impacto. | Media | Revisar la clasificación con criterios homogéneos de probabilidad e impacto y registrar también riesgos menores siguiendo la regla de Pareto, sin introducir riesgos artificiales. | Equipo revisado |
| RNFE-13 | Equipo | No está documentada la repartición de roles. | No queda claro quién actúa como Product Owner, Scrum Master, Developers, responsable de un artefacto o responsable de cada seguimiento. | Alta | Publicar una tabla de roles, responsabilidades y sustituciones; revisarla cuando cambie la composición o la carga del equipo. | Equipo revisado |
| RNFE-14 | Sprint 1 · Planning | La planificación tiene poca extensión y contenido. | No permite comprobar suficientemente el Sprint Goal, el alcance seleccionado, la capacidad, las tareas ni los criterios de terminado. | Media | Completar el Planning con objetivo, historias seleccionadas, estimaciones, capacidad, tareas, riesgos, dependencias y Definition of Done. | Equipo revisado |
| RNFE-15 | Sprint 1 · Review | La Review utiliza demasiado lenguaje técnico. | Se dificulta que los interesados inspeccionen el incremento y aporten feedback sobre el valor entregado. | Media | Explicar el incremento desde el comportamiento observable y el valor para el usuario; dejar los detalles técnicos como anexo. | Product Owner y equipo |
| RNFE-16 | Sprint 1 · Retrospective | La retrospectiva es demasiado escasa. | No deja evidencia suficiente de qué funcionó, qué falló ni qué acción concreta se aplicará. | Media | Registrar hechos, causas, acciones priorizadas, responsable y fecha de comprobación. | Scrum Master |
| RNFE-17 | Sprint 2 · Planning | La planificación tiene poca extensión. | La intención del Sprint queda menos trazable que la de los Sprints posteriores. | Media | Ampliar la ficha con Sprint Goal, alcance, capacidad, riesgos, tareas y Definition of Done. | Equipo revisado |
| RNFE-18 | Sprint 4 · Planning | La planificación es demasiado extensa y contiene detalles técnicos innecesarios. | Se dificulta la lectura y se mezcla el objetivo del Sprint con el diseño de la solución. | Media | Esquematizar la planificación y mover la información técnica detallada a documentos de diseño o tareas. | Equipo revisado |
| RNFE-19 | Sprint 4 · Review | La Review es correcta, pero algo extensa. | El resultado se vuelve menos accesible para interesados que necesitan conocer valor, evidencia y decisiones. | Media | Resumir cada historia con resultado, evidencia, incidencias, feedback y decisión sobre el Product Backlog. | Product Owner y equipo |
| RNFE-20 | Sprint 4 · Retrospective | La retrospectiva es correcta, pero algo extensa. | Las acciones importantes pueden quedar ocultas entre explicaciones secundarias. | Media | Separar observaciones, causas y acciones; cerrar con tres o cuatro compromisos verificables. | Scrum Master |
| RNFE-21 | Sprint 5 · Planning | La planificación es demasiado extensa y contiene detalles que deberían estar fuera del acta. | Reduce la claridad del Sprint Goal y dificulta la inspección rápida del compromiso. | Media | Usar una estructura breve: objetivo, historias, capacidad, riesgos, dependencias, criterios de terminado y acciones de planificación. | Equipo revisado |

## 5. Aspectos positivos

- La estructura de paquetes es coherente con el diseño planteado.
- Los Sprints 2 y 3 están bien gestionados.
- La documentación de las pruebas está bien estructurada y es clara.
- Existe buena comunicación mediante el servidor de Discord.
- El proyecto contiene un número elevado de criterios de aceptación.
- Las historias de usuario están, en general, bien redactadas.
- El alcance del proyecto está bien derivado de las historias de usuario.
- El diario constituye una base útil para un futuro informe y para analizar la
  distribución del trabajo a partir de la cronología.
- Los riesgos más relevantes están identificados y cuentan con buenos planes de
  mitigación.
- La funcionalidad del programa es amplia y está bien encaminada.
- El diagrama de clases favorece la legibilidad del código.

## 6. Dictamen

**Aceptado con acciones de mejora.**

Los objetivos principales del proyecto se han cubierto satisfactoriamente y se
observan fortalezas en el producto, las pruebas, el alcance y la documentación.
No obstante, deben corregirse antes del cierre de la revisión los problemas de
tamaño y claridad de las historias, la completitud del Product Backlog, la
distribución de trabajo, la asignación de roles y la evidencia de Planning,
Review, Retrospective y gestión de riesgos.

El dictamen no implica que cada hallazgo requiera otra reunión: los hallazgos
de gravedad media pueden cerrarse mediante seguimiento documental, mientras que
los de gravedad alta deben comprobarse explícitamente antes de dar por cerrada
la revisión.

## 7. Plan de seguimiento y compromisos

| Prioridad | Compromiso verificable | Evidencia de cierre | Fecha límite | Responsable |
|---|---|---|---|---|
| Alta | Dividir las historias grandes y eliminar dependencias entre historias. | Historias revisadas, estimadas y trazadas sin dependencias ambiguas. | 01/12/2026 | Equipo revisado |
| Alta | Completar el tablero y el Product Backlog con funcionalidades técnicas. | Tablero actualizado y backlog con historia, funcionalidad, tarea, prueba y estado. | 01/12/2026 | Product Owner y equipo |
| Alta | Repartir el trabajo y documentar los roles. | Matriz de roles y responsables; diario con la distribución por Sprint. | 01/12/2026 | Equipo revisado |
| Alta | Incorporar el seguimiento de riesgos a las retrospectivas. | Sección de riesgos en la próxima retrospectiva y acciones enlazadas al registro. | 01/12/2026 | Scrum Master |
| Media | Reescribir criterios ambiguos y separar lenguaje de usuario de solución técnica. | Criterios observables y descripción de usuario revisada. | 01/12/2026 | Equipo revisado |
| Media | Simplificar las actas de Planning, Review y Retrospective de los Sprints señalados. | Actas corregidas con objetivo, evidencia, decisiones y acciones claramente separadas. | 01/12/2026 | Scrum Master y equipo |

La comprobación del cierre corresponde al equipo revisor. Si queda pendiente
algún hallazgo de gravedad alta en la fecha límite, deberá abrirse una revisión
de seguimiento o actualizarse formalmente el dictamen.

## 8. Conformidad

- **Plazo de resolución:** 01/12/2026.
- **Equipo revisado:** Sergio Vázquez Fernández y Rodrigo Antequera Díaz.
- **Equipo revisor:** Carlos Jurado Holgado y Carlos Martín-Salas García.
- **Conformidad:** Validado por el equipo revisado y el equipo revisor.

## 9. Referencias metodológicas

- [Scrum Guide 2020](https://scrumguides.org/scrum-guide.html): eventos, roles,
  artefactos, Product Backlog, Sprint Goal, Sprint Review y Sprint
  Retrospective.
- [Introduction to the Sprint — Scrum.org](https://www.scrum.org/resources/introduction-sprint):
  relación entre Planning, Daily Scrum, Review y Retrospective dentro del
  Sprint.
- [Formal Technical Reviews — Software Engineering material](https://gyansanchay.csjmu.ac.in/wp-content/uploads/2023/06/SE-CSE-S307-Notes.pdf):
  estructura de informe, lista de problemas, decisión y seguimiento de las
  acciones correctivas.
- [ISO/IEC 20246:2017 — Work Product Reviews](https://www.iso.org/standard/69142.html):
  referencia para documentar revisiones de productos de trabajo y confirmar el
  cierre de las acciones.
