# Cómo aplicamos Scrum

> Basado en el Tema 3 (Scrum, G. Méndez) y en las técnicas de estimación ágil (E. P. Concepción).

## Roles
| Rol | Quién | Responsabilidad |
|---|---|---|
| **Product Owner** | El profesor (Gonzalo Rubén Méndez Pozo) | Único responsable del Product Backlog: contenido, orden y claridad. Maximiza el valor del producto. |
| **Scrum Master** | Carlos Jurado ([issue #28](https://github.com/riverri/IS1/issues/28)) | Vela por que Scrum se aplique bien. Facilita los eventos, controla los tiempos y elimina impedimentos. |
| **Equipo de Desarrollo** | Los 5 miembros (el SM también desarrolla) | Autoorganizado y multifuncional. Decide cuánto trabajo entra en el sprint y cómo hacerlo. |

El profesor, como Product Owner, decide el orden del Product Backlog y acepta en las Sprint Reviews lo que está terminado.

## Sprint
- Duración fija de **2 semanas**, que no cambia entre sprints. La teoría pone como máximo 1 mes; ajustar al calendario de entregas.
- Cada sprint empieza justo al terminar el anterior.
- Tiene un **Sprint Goal** (objetivo) y produce un **Incremento** "Terminado" y utilizable.

## Eventos
| Evento | Cuándo | Duración (sprint de 2 semanas) | Resultado |
|---|---|---|---|
| **Sprint Planning** | Día 1 | ≤ 2 h | Sprint Goal y **Sprint Backlog**: historias elegidas más el plan, con tareas de ≤ 1 día |
| **Daily Scrum** | Los días que trabajamos en el proyecto, por el chat del grupo (ver la nota) | Breve | ¿Qué hice para el objetivo? ¿Qué haré? ¿Hay impedimentos? |
| **Sprint Review** | Último día | ≤ 1 h | Demo del incremento. El PO dice qué está "Terminado" y se actualiza el Product Backlog |
| **Sprint Retrospective** | Tras la review | ≤ 45 min | Qué fue bien, qué mejorar y **al menos una mejora** que entra en el siguiente Sprint Backlog |

Las actas de cada sprint van en `docs/scrum/sprints/sprint-N.md` (ver la [plantilla](sprints/plantilla-sprint.md)) y se publican solas en la wiki. Las iteraciones de desarrollo del Sprint 1 tienen sus propias actas en [sprints/iteraciones/](sprints/iteraciones/).

## Artefactos y su equivalencia en GitHub
| Artefacto Scrum | En GitHub |
|---|---|
| Product Backlog | [product-backlog.md](product-backlog.md) y las fichas de [historias-de-usuario.md](../requisitos/historias-de-usuario.md). Se previó un issue por historia (plantilla "Historia de usuario"), pero no se hizo así: solo HU-17 tiene issue (#27). Los issues se usaron para fallos, tareas y la entrega final |
| Sprint Backlog | Desde el Sprint 4, las tareas del sprint en el [grafo del equipo](https://grafo-better.vercel.app), enlazadas con sus issues y pull requests ([decisión 0003](../decisiones/0003-seguimiento-en-el-grafo.md)). Hasta el Sprint 3 se previeron milestones, pero no se crearon entonces. El 07/12 se crearon los milestones `Sprint 1` a `Sprint 5` y `Entrega final`, y cada issue y pull request se asignó al sprint en el que se abrió o se fusionó: muestran lo que pasó, no lo que se planificó |
| Incremento | Rama `main` al final del sprint. Los tags `sprint-1` a `sprint-5` no se pusieron al cerrar cada sprint: se crean en la entrega final, sobre el último commit de `main` de cada sprint, junto con el tag `v1.0` y la release ([cómo publicar](../release/como-publicar.md)) |

## Tablero Kanban (GitHub Projects)
Desde la iteración 12 del Sprint 1 (2/10), cada tarea o fallo es un [issue](https://github.com/riverri/IS1/issues) con su etiqueta (`bug`, `tarea`, `documentación`, `entrega-final`, `iteracion-12`…) y su milestone (el sprint) y está en el tablero de la pestaña *Projects* del repositorio. Un PR que termina un issue lo cierra con `Closes #N` en su descripción. Desde el Sprint 4, el estado de cada tarea, sus dependencias y la carga de cada persona se siguen en el [grafo del equipo](https://grafo-better.vercel.app).

Columnas: `Product Backlog` → `Sprint Backlog` → `En curso` → `En revisión (PR)` → `Terminado`
- **Límite de trabajo en curso (WIP):** como máximo **1 tarea en curso por persona**. No se empieza otra hasta mover la anterior a revisión.
- **Nota sobre el Daily:** la Scrum Guide pide un Daily cada día. Como el equipo no trabaja todos los días en el proyecto, el Daily se hace por el chat del grupo los días que hay trabajo: cada uno escribe qué hizo, qué hará y si tiene algún bloqueo.
- El Daily se hace mirando el tablero: ¿qué está bloqueado?, ¿qué avanza más lento de lo esperado?

## Estimación
- **Puntos de historia**, que son relativos y no equivalen a horas. Escala Fibonacci: 1, 2, 3, 5, 8, 13, 20.
- Técnica prevista: **Planning Poker**. El PO explica la historia, cada miembro elige carta en secreto y se revelan a la vez. Si hay mucha diferencia, los extremos explican su voto y se repite. **No llegó a aplicarse:** quedó como acción de mejora en el Sprint 1 y no se cumplió. En la práctica, los puntos se pusieron sin votación del equipo, y desde el Sprint 3 se planifica con las horas del [modelo de estimación](../requisitos/historias-de-usuario.md#estimación).
- Una historia de más de 13 puntos es demasiado grande y se divide.
- **Velocidad** = puntos terminados por sprint. La del Sprint 1 no sirve para planificar porque casi todo el código se hizo con IA en dos días; hasta tener la de un sprint normal, se planifica con las horas estimadas de cada historia (ver [métricas](metricas.md)).
- Seguimiento con un **burndown**: puntos pendientes por día del sprint.

### Cómo cambió la forma de estimar

| Sprint | Unidad | Método | Quién estimaba | Comparación con lo real |
|---|---|---|---|---|
| [1](sprints/sprint-1.md) | Puntos por iteración | Ninguno al planificar el sprint; puntos puestos en cada iteración | Una persona, que desarrolló con IA | No; la velocidad (214) no sirve para planificar |
| [2](sprints/sprint-2.md) | — | Los objetivos no se estimaron; estimar fue un objetivo del sprint (prioridades el 16/10, modelo de horas y coste de la IA el 20/10) | — | No |
| [3](sprints/sprint-3.md) | Horas por tarea | Horas estimadas por tarea (20 h) | No consta en el acta | No; no se apuntaron las horas reales |
| [4](sprints/sprint-4.md) | Horas por tarea | Horas estimadas por tarea (32 h) | No consta en el acta | Sí: 35,3 h reales. El total se acerca, pero las filas fallan mucho |

El Sprint 5 se añadirá cuando esté cerrado. Qué hicimos mal y qué haríamos desde el principio está en la [reflexión sobre las estimaciones](metricas.md#reflexión-sobre-las-estimaciones).

## Priorización
Método **MoSCoW** (Must / Should / Could / Won't), indicado en el [Product Backlog](product-backlog.md). El MVP son los **Must**.

## Definition of Ready (una historia puede entrar en un sprint si…)
- Sigue el formato *Como… quiero… para…*.
- Tiene criterios de aceptación *Dado… cuando… entonces…*.
- Está estimada en puntos y mide ≤ 13.
- Sus dependencias están terminadas o dentro del mismo sprint.

## Definition of Done (una historia está "Terminada" si…)
- Cumple todos sus criterios de aceptación.
- El código está en `main` mediante un PR revisado y aprobado por al menos 1 compañero.
- Tiene pruebas automáticas de la lógica (cuotas, saldo, resolución…) y pasan.
- Sus criterios de aceptación están en la [matriz de trazabilidad](../requisitos/trazabilidad.md), cada uno con su prueba.
- La web se ve y se usa bien en móvil y en ordenador (HU-09).
- La documentación afectada está actualizada.
- Se ha enseñado en la Sprint Review y el PO la ha aceptado.
