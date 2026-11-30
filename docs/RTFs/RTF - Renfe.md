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

### Criterios y referencias aplicados

Para establecer los criterios de revisión también se siguió la documentación
proporcionada por el profesor en clase, especialmente la relativa a Scrum,
historias de usuario, Product Backlog, pruebas, gestión de riesgos y revisiones
técnicas formales. Las referencias complementarias se utilizaron con la
siguiente función:

- **Historias de usuario, épicas y personas:**
  [freeCodeCamp — How to Write User Stories, Epics, and Personas](https://www.freecodecamp.org/news/how-to-write-user-stories-epics-pesonas/),
  para comprobar que las historias expresan actor, necesidad y valor, y que las
  épicas se definen como objetivos que agrupan historias relacionadas.
- **Criterios 3C e INVEST:**
  [Visual Paradigm — 3C and INVEST Guide](https://www.visual-paradigm.com/scrum/3c-and-invest-guide/),
  para revisar que las historias sean conversables, colaborativas y confirmables
  y que cumplan los criterios INVEST.
- **Calidad de historias y tareas:**
  [XP123 — INVEST in Good Stories and Smart Tasks](https://xp123.com/invest-in-good-stories-and-smart-tasks/),
  para valorar independencia, negociabilidad, valor, estimabilidad, tamaño
  reducido y verificabilidad.
- **Product Backlog y planificación:**
  [Jeff Patton — The New Backlog](https://jpattonassociates.com/the-new-backlog/),
  para comprobar que el backlog conecta objetivos, funcionalidades, historias y
  entregas, en lugar de ser solo una lista de tareas.
- **Scrum y sus eventos:** la [Scrum Guide 2020](https://scrumguides.org/scrum-guide.html)
  y [Scrum.org — Introduction to the Sprint](https://www.scrum.org/resources/introduction-sprint),
  para revisar Product Backlog, Sprint Planning, Daily Scrum, Sprint Review,
  Sprint Retrospective, Sprint Goal, Sprint Backlog, Incremento y Definition of
  Done.
- **Pruebas y TDD:**
  [Robert C. Martin — The Three Rules of TDD](http://butunclebob.com/ArticleS.UncleBob.TheThreeRulesOfTdd),
  para comprobar que los criterios de aceptación se pueden verificar mediante
  pruebas y que el desarrollo mantiene un ciclo de prueba, implementación y
  refactorización.
- **Control de versiones:** [Pro Git](https://git-scm.com/book/en/v2), para
  revisar commits, ramas, integración y trazabilidad de cambios.
- **Trabajo colaborativo en GitHub:** [GitHub Docs — Hello World](https://docs.github.com/es/get-started/using-github/hello-world),
  para revisar el uso de repositorios, ramas, commits y pull requests.
- **Revisión técnica formal:** los documentos proporcionados por el profesor y
  la referencia de [Formal Technical Reviews](https://gyansanchay.csjmu.ac.in/wp-content/uploads/2023/06/SE-CSE-S307-Notes.pdf),
  para organizar la lista de hallazgos, el dictamen y el seguimiento de acciones.

## 3. Artefactos revisados

- Historias de usuario.
- Product Backlog, tablero Kanban o equivalente y diario de trabajo.
- Gestión de riesgos.
- Pruebas y documentación asociada.
- Organización y composición del equipo.
- Documentación de los Sprints 1, 2, 3, 4 y 5, incluyendo Planning, Review y
  Retrospective.

## 4. Lista de hallazgos

La tabla resume cada hallazgo en una frase. Las fichas posteriores conservan
únicamente el área, el hallazgo, su impacto y la acción recomendada.

| ID | Área | Hallazgo | Impacto | Gravedad | Acción recomendada | Responsable |
|---|---|---|---|---|---|---|
| RNFE-01 | Historias de usuario | Las épicas se usan como encabezados sin definición formal. | Se pierde la relación entre objetivos e historias hijas. | Media | Definir objetivo, alcance, valor, salida y relación con las historias. | Equipo revisado |
| RNFE-02 | Historias de usuario | Se expresan dependencias entre historias. | La planificación y el seguimiento se vuelven ambiguos. | Media | Trasladar dependencias al backlog, funcionalidades técnicas o matriz de dependencias. | Equipo revisado |
| RNFE-03 | Historias de usuario | Algunas historias son demasiado grandes. | Se dificulta estimar, desarrollar y verificar el trabajo del Sprint. | Alta | Dividirlas por valor entregable y comportamiento independiente. | Equipo revisado |
| RNFE-04 | Historias de usuario | Hay expresiones generales y criterios ambiguos. | No se puede decidir objetivamente si una historia está terminada. | Alta | Redactar resultados observables y condiciones verificables. | Equipo revisado |
| RNFE-05 | Historias de usuario | Algunas descripciones contienen términos técnicos. | Se condiciona la solución y se pierde el punto de vista del usuario. | Media | Reservar la solución técnica para criterios, tareas o funcionalidades. | Equipo revisado |
| RNFE-06 | Control de versiones | El trabajo está distribuido de forma desigual. | Se concentran conocimiento y riesgo en pocas personas. | Alta | Repartir historias, registrar responsables y revisar la distribución. | Equipo revisado |
| RNFE-07 | Control de versiones | Algunos commits son demasiado generales. | Disminuye la trazabilidad entre cambio, historia, revisión y prueba. | Media | Usar commits concretos vinculados a una historia. | Equipo revisado |
| RNFE-08 | Backlog | El tablero Kanban no está completo ni actualizado. | El estado del trabajo no es inspeccionable. | Alta | Completar estados, responsables, fechas y criterios de entrada/salida. | Product Owner y equipo |
| RNFE-09 | Backlog | El Product Backlog no descompone las historias en funcionalidades técnicas. | Falta una guía operativa para construir y probar el producto. | Alta | Añadir funcionalidades, tareas, pruebas y dependencias. | Product Owner y equipo |
| RNFE-10 | Gestión de riesgos | Persisten riesgos sobre la distribución del trabajo. | Pueden aparecer retrasos, dependencia de personas y pérdida de conocimiento. | Alta | Registrar probabilidad, impacto, responsable, disparador, mitigación y contingencia. | Scrum Master y equipo |
| RNFE-11 | Gestión de riesgos | Las retrospectivas no actualizan riesgos explícitamente. | Las mejoras no se relacionan con la evolución del riesgo. | Media | Añadir una sección de riesgos en cada retrospectiva. | Scrum Master |
| RNFE-12 | Gestión de riesgos | La proporción entre riesgos altos y bajos está descompensada. | Se pueden ocultar problemas frecuentes de menor impacto. | Media | Revisar la clasificación con criterios homogéneos y registrar riesgos menores reales. | Equipo revisado |
| RNFE-13 | Equipo | No está documentada la distribución de roles. | No quedan claras responsabilidades ni sustituciones. | Alta | Publicar y mantener una matriz de roles y responsabilidades. | Equipo revisado |
| RNFE-14 | Sprint 1 · Planning | El Planning tiene poca extensión y contenido. | No se puede comprobar bien el objetivo, alcance, capacidad y tareas. | Media | Completar objetivo, historias, estimaciones, capacidad, riesgos y Definition of Done. | Equipo revisado |
| RNFE-15 | Sprint 1 · Review | La Review usa demasiado lenguaje técnico. | Se dificulta inspeccionar el valor entregado y obtener feedback. | Media | Explicar comportamiento y valor; mover detalles técnicos a anexos. | Product Owner y equipo |
| RNFE-16 | Sprint 1 · Retrospective | La retrospectiva es demasiado escasa. | No quedan claras las causas ni las acciones de mejora. | Media | Registrar hechos, causas, acciones, responsables y fecha de comprobación. | Scrum Master |
| RNFE-17 | Sprint 2 · Planning | El Planning tiene poca extensión. | El objetivo del Sprint queda menos trazable. | Media | Añadir objetivo, alcance, capacidad, riesgos, tareas y Definition of Done. | Equipo revisado |
| RNFE-18 | Sprint 4 · Planning | El Planning es demasiado extenso y técnico. | Se mezcla el objetivo con el diseño y se dificulta la lectura. | Media | Esquematizarlo y trasladar los detalles técnicos a otros documentos. | Equipo revisado |
| RNFE-19 | Sprint 4 · Review | La Review es correcta, pero demasiado extensa. | Se dificulta identificar valor, evidencia y decisiones. | Media | Resumir resultado, evidencia, incidencias, feedback y decisiones. | Product Owner y equipo |
| RNFE-20 | Sprint 4 · Retrospective | La retrospectiva es correcta, pero demasiado extensa. | Las acciones importantes pueden quedar ocultas. | Media | Separar observaciones, causas y acciones verificables. | Scrum Master |
| RNFE-21 | Sprint 5 · Planning | El Planning es demasiado extenso y detallado. | Se reduce la claridad del objetivo y del compromiso del Sprint. | Media | Usar una estructura breve con objetivo, historias, capacidad, riesgos y acciones. | Equipo revisado |

### RNFE-01

- **Área:** Historias de usuario.
- **Hallazgo:** Las épicas se usan como encabezados sin definición formal.
- **Impacto:** Se pierde la relación entre objetivos e historias hijas.
- **Acción recomendada:** Definir objetivo, alcance, valor, salida y relación con las historias hijas.

### RNFE-02

- **Área:** Historias de usuario.
- **Hallazgo:** Se expresan dependencias entre historias.
- **Impacto:** La planificación y el seguimiento se vuelven ambiguos.
- **Acción recomendada:** Trasladar las dependencias al backlog, a las funcionalidades técnicas o a una matriz de dependencias.

### RNFE-03

- **Área:** Historias de usuario.
- **Hallazgo:** Algunas historias son demasiado grandes.
- **Impacto:** Se dificulta estimar, desarrollar y verificar el trabajo del Sprint.
- **Acción recomendada:** Dividirlas por valor entregable y comportamiento independiente.

### RNFE-04

- **Área:** Historias de usuario.
- **Hallazgo:** Hay expresiones generales y criterios ambiguos.
- **Impacto:** No se puede decidir objetivamente si una historia está terminada.
- **Acción recomendada:** Redactar resultados observables y condiciones verificables.

### RNFE-05

- **Área:** Historias de usuario.
- **Hallazgo:** Algunas descripciones contienen términos técnicos.
- **Impacto:** Se condiciona la solución y se pierde el punto de vista del usuario.
- **Acción recomendada:** Reservar la solución técnica para criterios, tareas o funcionalidades.

### RNFE-06

- **Área:** Control de versiones.
- **Hallazgo:** El trabajo está distribuido de forma desigual.
- **Impacto:** Se concentran conocimiento y riesgo en pocas personas.
- **Acción recomendada:** Repartir historias, registrar responsables y revisar la distribución.

### RNFE-07

- **Área:** Control de versiones.
- **Hallazgo:** Algunos commits son demasiado generales.
- **Impacto:** Disminuye la trazabilidad entre cambio, historia, revisión y prueba.
- **Acción recomendada:** Usar commits concretos vinculados a una historia.

### RNFE-08

- **Área:** Backlog.
- **Hallazgo:** El tablero Kanban no está completo ni actualizado.
- **Impacto:** El estado del trabajo no es inspeccionable.
- **Acción recomendada:** Completar estados, responsables, fechas y criterios de entrada/salida.

### RNFE-09

- **Área:** Backlog.
- **Hallazgo:** El Product Backlog no descompone las historias en funcionalidades técnicas.
- **Impacto:** Falta una guía operativa para construir y probar el producto.
- **Acción recomendada:** Añadir funcionalidades, tareas, pruebas y dependencias.

### RNFE-10

- **Área:** Gestión de riesgos.
- **Hallazgo:** Persisten riesgos sobre la distribución del trabajo.
- **Impacto:** Pueden aparecer retrasos, dependencia de personas y pérdida de conocimiento.
- **Acción recomendada:** Registrar probabilidad, impacto, responsable, disparador, mitigación y contingencia.

### RNFE-11

- **Área:** Gestión de riesgos.
- **Hallazgo:** Las retrospectivas no actualizan riesgos explícitamente.
- **Impacto:** Las mejoras no se relacionan con la evolución del riesgo.
- **Acción recomendada:** Añadir una sección de riesgos en cada retrospectiva.

### RNFE-12

- **Área:** Gestión de riesgos.
- **Hallazgo:** La proporción entre riesgos altos y bajos está descompensada.
- **Impacto:** Se pueden ocultar problemas frecuentes de menor impacto.
- **Acción recomendada:** Revisar la clasificación con criterios homogéneos y registrar riesgos menores reales.

### RNFE-13

- **Área:** Equipo.
- **Hallazgo:** No está documentada la distribución de roles.
- **Impacto:** No quedan claras responsabilidades ni sustituciones.
- **Acción recomendada:** Publicar y mantener una matriz de roles y responsabilidades.

### RNFE-14

- **Área:** Sprint 1 · Planning.
- **Hallazgo:** El Planning tiene poca extensión y contenido.
- **Impacto:** No se puede comprobar bien el objetivo, alcance, capacidad y tareas.
- **Acción recomendada:** Completar objetivo, historias, estimaciones, capacidad, riesgos y Definition of Done.

### RNFE-15

- **Área:** Sprint 1 · Review.
- **Hallazgo:** La Review usa demasiado lenguaje técnico.
- **Impacto:** Se dificulta inspeccionar el valor entregado y obtener feedback.
- **Acción recomendada:** Explicar comportamiento y valor; mover detalles técnicos a anexos.

### RNFE-16

- **Área:** Sprint 1 · Retrospective.
- **Hallazgo:** La retrospectiva es demasiado escasa.
- **Impacto:** No quedan claras las causas ni las acciones de mejora.
- **Acción recomendada:** Registrar hechos, causas, acciones, responsables y fecha de comprobación.

### RNFE-17

- **Área:** Sprint 2 · Planning.
- **Hallazgo:** El Planning tiene poca extensión.
- **Impacto:** El objetivo del Sprint queda menos trazable.
- **Acción recomendada:** Añadir objetivo, alcance, capacidad, riesgos, tareas y Definition of Done.

### RNFE-18

- **Área:** Sprint 4 · Planning.
- **Hallazgo:** El Planning es demasiado extenso y técnico.
- **Impacto:** Se mezcla el objetivo con el diseño y se dificulta la lectura.
- **Acción recomendada:** Esquematizarlo y trasladar los detalles técnicos a otros documentos.

### RNFE-19

- **Área:** Sprint 4 · Review.
- **Hallazgo:** La Review es correcta, pero demasiado extensa.
- **Impacto:** Se dificulta identificar valor, evidencia y decisiones.
- **Acción recomendada:** Resumir resultado, evidencia, incidencias, feedback y decisiones.

### RNFE-20

- **Área:** Sprint 4 · Retrospective.
- **Hallazgo:** La retrospectiva es correcta, pero demasiado extensa.
- **Impacto:** Las acciones importantes pueden quedar ocultas.
- **Acción recomendada:** Separar observaciones, causas y acciones verificables.

### RNFE-21

- **Área:** Sprint 5 · Planning.
- **Hallazgo:** El Planning es demasiado extenso y detallado.
- **Impacto:** Se reduce la claridad del objetivo y del compromiso del Sprint.
- **Acción recomendada:** Usar una estructura breve con objetivo, historias, capacidad, riesgos y acciones.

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
- [How to Write User Stories, Epics, and Personas — freeCodeCamp](https://www.freecodecamp.org/news/how-to-write-user-stories-epics-pesonas/):
  referencia para redactar historias, épicas y personas desde la perspectiva
  del usuario.
- [3C and INVEST Guide — Visual Paradigm](https://www.visual-paradigm.com/scrum/3c-and-invest-guide/):
  criterios 3C e INVEST para valorar la calidad de las historias de usuario.
- [INVEST in Good Stories and Smart Tasks — XP123](https://xp123.com/invest-in-good-stories-and-smart-tasks/):
  referencia para historias independientes, negociables, valiosas, estimables,
  pequeñas y comprobables.
- [The New Backlog — Jeff Patton](https://jpattonassociates.com/the-new-backlog/):
  referencia para organizar el backlog como un mapa de producto y mantener la
  relación entre objetivos, funcionalidades e historias.
- [Pro Git](https://git-scm.com/book/en/v2): documentación de referencia para
  commits, ramas, integración y trazabilidad del trabajo en Git.
- [Hello World — GitHub Docs](https://docs.github.com/es/get-started/using-github/hello-world):
  referencia para repositorios, ramas, commits y pull requests en GitHub.
- [The Three Rules of TDD — Robert C. Martin](http://butunclebob.com/ArticleS.UncleBob.TheThreeRulesOfTdd):
  referencia para relacionar pruebas, implementación incremental y criterios
  verificables.
- **Documentos proporcionados por el profesor en sus clases:** material docente
  utilizado como referencia para el proceso Scrum, las revisiones técnicas
  formales y la gestión de los productos de trabajo.
