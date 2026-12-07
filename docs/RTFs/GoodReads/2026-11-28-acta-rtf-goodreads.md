# Acta de la RTF recibida del grupo GoodReads

Better (riverri/IS1) · Ingeniería del Software I

| Campo | Detalle |
| --- | --- |
| Producto revisado | Historias de usuario (`docs/requisitos/historias-de-usuario.md`) y gestión de riesgos (página [Gestión de riesgos](https://github.com/riverri/IS1/wiki/Gestión-de-riesgos) de la wiki), en su estado del 27/11/2026 |
| Equipo revisor | Grupo GoodReads (grupo 3 de la asignatura). El informe no dice quién lo firma |
| Informe de partida | [Revisión grupo 3 (5).pdf](Revisi%C3%B3n%20grupo%203%20%285%29.pdf), subido al repositorio el 28/11/2026 (#176) |
| Fecha y duración de la reunión | *A rellenar por el equipo.* Si no hubo reunión, se indica aquí |
| Acta redactada | 07/12/2026, a partir del informe y del estado del repositorio. La respuesta de cada hallazgo dice qué se ha corregido y dónde, para que se pueda comprobar |

## 1. Asistentes y roles

*A rellenar por el equipo: quién estuvo por cada grupo y con qué papel (jefe de la revisión, secretario, autor del producto, revisores).*

| Asistente | Grupo | Papel |
| --- | --- | --- |
| | GoodReads | |
| | Better (Grupo 4) | |

## 2. Resumen del informe

El informe valora bien la base de los dos productos. Las historias siguen casi todas el esquema *Como… quiero… para…*, con criterios *Dado / Cuando / Entonces* identificados y trazados con las pruebas. La gestión de riesgos usa un método reconocido (Boehm con SQAS-SEI adaptado), y sus exposiciones están bien calculadas.

Lo que pide mejorar:
- **En las historias:** las que no benefician al usuario, los enunciados ambiguos, el detalle técnico, el tamaño de algunas historias, los solapamientos, las prioridades y algunas tablas que no cuadran.
- **En los riesgos:** el plan de los riesgos altos, los riesgos que ya son problemas, los solapamientos, la precisión de los indicadores, el realismo de algunas acciones, la cobertura y la actualización del plan.

El informe no da una nota ni un dictamen.

## 3. Hallazgos y respuesta del equipo

**Estado:** **Corregido** (con la fecha y dónde comprobarlo) · **Pendiente** (se acepta y falta hacerlo) · **Se mantiene** (no se cambia, con el motivo).

### 3.1 Historias de usuario

| ID | Hallazgo del grupo GoodReads | Respuesta y estado |
| --- | --- | --- |
| H-01 | HU-93 (Publicidad) no beneficia al usuario: su actor es el Product Owner y su criterio no se puede probar | **Corregido (27/11).** Se descartó porque no era una historia de usuario y se deja su hueco. La exportación del historial, que compartía número, es HU-114 |
| H-02 | HU-85 (Tiempo de carga) tiene un actor que no existe («cliente») y un objetivo que no se puede medir | **Corregido (27/11).** Se descartó como historia y pasó a ser el requisito no funcional [RNF-01](../../requisitos/requisitos-no-funcionales.md), con criterios medibles y sus pruebas |
| H-03 | El «para» de HU-01 beneficia al sistema, no a quien la pide | **Pendiente.** Reescribir el «para» desde el creador: que las cuotas reflejen el nivel real de cada equipo |
| H-04 | Se definen tres actores, pero aparecen otros: cliente (HU-85), administrador (HU-21) y Product Owner (HU-93) | **Corregido en parte.** HU-85 y HU-93 ya no son historias. **Pendiente:** HU-21 sigue con «administrador»; tiene que ser el creador de apuestas |
| H-05 | Valores sin concretar: plazo del enlace caducado (CA-17.2), saldo de bienvenida y periodo de recarga (HU-14), contraseña «válida» (HU-11 y HU-47) y la sigla G/E/P (HU-03 y HU-20) | **Pendiente.** Escribir los valores que ya usa la aplicación y cambiar G/E/P por 1X2 |
| H-06 | HU-18 no aclara qué «perderé»; HU-12 no concreta qué es «de forma segura» | **Pendiente.** Concretar en los criterios: lo que se pierde al borrar la cuenta y el límite de intentos de inicio de sesión |
| H-07 | Enunciado y criterios no coinciden: HU-01 (deportistas), HU-10 (límite semanal) y HU-36 (ordenar por saldo) | **Pendiente.** Añadir los criterios que faltan o ajustar el enunciado a lo que hace la aplicación |
| H-08 | CA-75.1, CA-82.2 y CA-88.2 juntan demasiado | **Corregido en parte (07/12).** CA-75.1 ya no remite a otras historias: lo que estaba repartido en HU-102 a HU-104 son ahora criterios propios de HU-75 (CA-75.5 a CA-75.7). **Pendiente:** dividir CA-82.2 y CA-88.2 |
| H-09 | Los criterios «recibo un correo» no explican que, sin servidor de correo, se escribe en la consola | **Corregido en parte.** HU-77 y HU-92 lo explican, y HU-11 tiene el plan B sin servidor de correo (CA-11.5, [decisión 0008](../../decisiones/0008-registro-sin-servidor-de-correo.md)). **Pendiente:** una nota general en la Definition of Done |
| H-10 | Detalle técnico en las historias (clases de prueba, PR, ADR, LMSR, Render) y el bloque de estimación al principio del documento | **Se mantiene, por ahora.** Las referencias a pruebas y PR son las que piden las revisiones para comprobar cada historia. **Pendiente:** llevar el bloque de estimación a un documento aparte |
| H-11 | No se encuentra la justificación INVEST | **Corregido (27/11).** Está en [invest.md](../../requisitos/invest.md), historia por historia, y se enlaza desde el documento de historias y la wiki |
| H-12 | Historias grandes: HU-03 (11 puntos), HU-01, HU-21 y HU-52 (8). HU-52 junta tres tipos de apuesta, HU-21 la carga manual y la de la API (y CA-21.2 dice «fuera del MVP» aunque está hecha), y HU-107 mezcla aplicar y caducar bloqueos | **Corregido en parte.** HU-03 pasó a 13 puntos el 27/11, porque 11 no es de la escala de Fibonacci (RTF del Taller). **Pendiente:** quitar «fuera del MVP» de CA-21.2 y valorar dividir HU-52, HU-21 y HU-107 |
| H-13 | HU-04 y HU-25 se solapan: las dos lanzan la resolución de las apuestas | **Corregido (07/12).** CA-04.1 se queda en introducir el resultado; resolver las apuestas es cosa de HU-25 |
| H-14 | HU-75 y HU-102 a HU-104 repiten la misma regla | **Corregido (07/12).** HU-102 a HU-104 se descartan por duplicadas y se deja su hueco. Lo que añadían HU-103 y HU-104 son ahora CA-75.5 a CA-75.7, con las mismas pruebas |
| H-15 | HU-108 a HU-110 están casi cubiertas por HU-51 | **Corregido (07/12).** Se descartan por duplicadas y se deja su hueco |
| H-16 | HU-102 a HU-107 y HU-111 a HU-113 están integradas sin estimar; una nota las llama «propuestas» | **Corregido (30/11 y 07/12).** Se estimaron el 30/11 (#178). La nota desapareció con HU-104 |
| H-17 | Prioridades: HU-09 (móvil) en 5, HU-46 por encima de HU-03, HU-20 y HU-25, HU-93 en 2 y HU-51 en 4 con sus ampliaciones en 3 | **Corregido en parte.** HU-93 ya no existe. **Pendiente:** el orden del backlog lo decide el Product Owner; se le llevarán HU-09, HU-46 y HU-51 |
| H-18 | HU-54: 153 líneas en vez de 164 (puntos × 82), y CA-54.1 no concreta qué nombre está prohibido | **Pendiente.** Poner 164 líneas y concretar CA-54.1 con el mismo criterio que CA-11.3 |
| H-19 | HU-93 tiene datos distintos en el resumen y en la ficha | **Corregido (27/11).** HU-93 es un hueco, sin datos |
| H-20 | Al final del documento quedan dos frases del PDF original sin número de historia | **Pendiente.** Quitarlas o dejarlas como nota de origen en HU-14 y en HU-08, HU-19 y HU-20 |

### 3.2 Gestión de riesgos

La gestión de riesgos tiene una versión nueva del 07/12 que responde a todos estos hallazgos ([Gestión de riesgos](https://github.com/riverri/IS1/wiki/Gestión-de-riesgos), apartado «Cambios respecto a la versión del 1 de noviembre»).

| ID | Hallazgo del grupo GoodReads | Respuesta y estado |
| --- | --- | --- |
| R-01 | Solo los 4 intolerables tienen plan completo; los 8 altos no tienen reducción. La regla de Pareto no lo justifica (los 4 suman un 31 % de la exposición). Doce riesgos no aparecen en la planificación | **Corregido (07/12).** Los 12 intolerables y altos tienen plan RSGR completo (secciones 3.1 a 3.12) y los medios, una medida de reducción y un momento de revisión (3.13). El plan reconoce que la regla de Pareto no se cumple, porque la exposición está repartida, y cubre el 83 % por niveles. Todos los intolerables, altos y medios están en la planificación temporal (sección 4) |
| R-02 | R21, R01, R06 y R20 ya están pasando: son problemas. R18 es una clave comprometida que hay que cambiar ya | **Corregido en parte (07/12).** Nueva sección 2.5 con los riesgos que ya son problemas y su acción inmediata. **Pendiente:** cambiar la clave de R18. No consta que se haya cambiado |
| R-03 | R07, R19 y R21 dicen casi lo mismo; R03 y R20 también; R02 y R22 comparten causa | **Corregido (07/12).** R19 se une a R07 y R22 a R02. R03 frente a R20 y R07 frente a R21 dicen qué cubre cada uno |
| R-04 | Descripciones sin consecuencia (R06, R11, R13, R14 y R17) e indicadores sin límite en R21, R07 y R01 | **Corregido (07/12).** Todas las descripciones dicen su consecuencia. R21 fija 400 líneas de código como máximo por PR y define qué es «saber explicar»; R07 dice quién convoca y evalúa el simulacro y qué es aprobarlo; el disparador de R01 baja del 50 % al 35 % |
| R-05 | Acciones poco realistas: R21 no define una sesión de revisión ni reserva tiempo para revisar; la contingencia de R07 llega en el Sprint 7, tarde | **Corregido (07/12).** El máximo de 400 líneas son unas tres horas al ritmo medido (138 líneas por hora), y se reserva un tercio de las horas de cada sprint para revisar. La contingencia de R07 se hace en la semana siguiente al simulacro |
| R-06 | Faltan CoinGecko, GitHub y la herramienta de IA; R13 y R10 hablan de cosas que no se construyen; R04 usa cifras sin fuente | **Corregido (07/12).** R09 incluye CoinGecko; nuevos R23 (GitHub) y R24 (herramienta de IA). R10 pasa a ser los errores en la lógica del dinero y R13 los fallos de seguridad en cuentas, correo y sesiones. R04 cita los 63 puntos de módulos ajenos a la visión, con su fuente |
| R-07 | El rótulo dice «1 de noviembre» con secciones del 27/11; el contexto sigue en el Sprint 3; falta el simulacro del Sprint 4 en el seguimiento; las 283 pruebas de R11 están desfasadas; el resumen dice que los técnicos son medios o bajos, pero R10 es alto | **Corregido (07/12).** Versión del 7/12 con el contexto del cierre del Sprint 5 (108 historias y 783 pruebas). El seguimiento recoge que el simulacro del Sprint 4 no se hizo. El resumen dice qué riesgos técnicos son altos (R10 y R12) |

## 4. Acciones pendientes

| Hallazgos | Acción | Responsable | Evidencia para comprobarlo |
| --- | --- | --- | --- |
| R-02 | Cambiar la clave de football-data.org y ponerla en Render | Quien registró la clave | Variable `FOOTBALL_DATA_TOKEN` cambiada en Render; la sección 2.5 de la gestión de riesgos lo marca como cerrado |
| H-03 a H-07, H-18 y H-20 | Concretar valores, actores y criterios en el documento de historias | *A asignar* | Fichas corregidas en `historias-de-usuario.md` |
| H-08 y H-12 | Dividir CA-82.2 y CA-88.2; quitar «fuera del MVP» de CA-21.2; valorar dividir HU-52, HU-21 y HU-107 | *A asignar* | Fichas y trazabilidad actualizadas |
| H-09 y H-10 | Nota general sobre el correo en la Definition of Done; bloque de estimación en un documento aparte | *A asignar* | `proceso.md` y documento de estimación |
| H-17 | Llevar las prioridades de HU-09, HU-46 y HU-51 al Product Owner | Scrum Master | Decisión del Product Owner en el backlog |

## 5. Dictamen

El informe del grupo GoodReads no incluye dictamen. A la vista de lo corregido, se propone **aceptar con modificaciones, sin necesidad de una nueva RTF**: las correcciones se comprueban en el repositorio. Este dictamen lo tiene que confirmar el grupo GoodReads.

## 6. Registro de conformidad

| Participante | Representación | Firma |
| --- | --- | --- |
| | Grupo GoodReads · Revisión | \_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_ |
| | Better (Grupo 4) · Equipo revisado | \_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_\_ |
