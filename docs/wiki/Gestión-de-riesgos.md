# Gestión de riesgos

Plan de Reducción, Supervisión y Gestión del Riesgo (**RSGR**) del proyecto. **Versión del 7 de diciembre de 2026**, al cerrar el Sprint 5. Sustituye a la del 1 de noviembre, ampliada el 27/11, y se revisa en cada retrospectiva. El 16/12 se puso al día el estado de R08, R10, R28 y de los issues de la entrega final con lo que hay en el repositorio (secciones 2.5 y 6); la valoración de los riesgos no se ha cambiado.

Esta página es el único registro de riesgos del proyecto, con una sola numeración (R01 a R31). El PDF [`docs/scrum/gestion-riesgos.pdf`](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/scrum/gestion-riesgos.pdf) es la versión del 1/11 y se conserva como histórico. La tabla antigua `docs/scrum/TablaRiesgos.md`, que contradecía a esta, se borró el 27/11.

## 1. Introducción

Un **riesgo** es todo aquello que pueda afectar negativamente al proyecto. No todos preocupan igual, así que este plan identifica los riesgos, los valora, decide cuáles se tratan con más detalle y define qué hacer con cada uno.

Se sigue una **estrategia proactiva**: los riesgos se identifican y valoran antes de que ocurran, se priorizan y se prepara un plan para evitarlos, con planes de contingencia por si se hacen reales. Lo contrario sería la estrategia reactiva, que solo «apaga fuegos» cuando ya hay un problema. El método es el de **Boehm**, con la tabla de probabilidad y consecuencias **SQAS-SEI**.

Un riesgo que ya ha ocurrido deja de ser un riesgo: es un **problema** y se trata con acciones inmediatas. De ese riesgo solo queda la parte que todavía puede pasar. Por eso esta versión separa los problemas (sección 2.5) de los riesgos.

| Fase | Paso | Dónde |
|---|---|---|
| Valoración del riesgo | Identificación | Sección 2.1 |
| | Análisis | Sección 2.2 |
| | Priorización | Secciones 2.3 y 2.4 |
| | Riesgos que ya son problemas | Sección 2.5 |
| Control del riesgo | Planificación | Secciones 3 y 4 |
| | Resolución | Sección 3 (gestión de cada riesgo) |
| | Monitorización | Sección 3 (supervisión), sección 4 y sección 6 |

**Contexto del proyecto (7/12):**
- Equipo de cinco estudiantes. El profesor actúa como Product Owner y el Scrum Master es Carlos Jurado.
- Scrum con sprints de dos semanas. Se planificaron seis, pero por los exámenes el Sprint 5 (18/11 – 1/12) ha sido el último. Lo que queda hasta la entrega final del 18/12 es cerrar el proyecto: actas, memoria, release y defensa.
- La aplicación tiene 108 historias de usuario (46 hechas y 54 integradas en `main`) y 794 pruebas automáticas en 127 clases ([totales](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/requisitos/totales.md)). Casi todo el código se ha generado con IA: el Sprint 1 se programó en dos días, y en el Sprint 5 se hicieron 24 historias, las 16 planificadas y 8 que se adelantaron del Sprint 6 al saber que sería el último, y entraron en `main` otras 13 que se habían programado en ramas en los Sprints 3 y 4.
- El proyecto ha pasado tres revisiones técnicas formales: la del grupo Taller (27/11), la interna (28/11) y la del grupo GoodReads (28/11). Las tres señalaron fallos de este plan, y esta versión los corrige ([RTF](https://github.com/riverri/Better-Web-de-Apuestas/tree/main/docs/RTFs)).
- La nota es individual: proyecto (40 %), defensa sobre lo aprendido en el proyecto (30 %) y examen (30 %).

**Cambios respecto a la versión del 1 de noviembre:**
- **Contexto y valoración al día** con lo que pasó en los Sprints 4 y 5. Suben R06, R08, R12 y R20, porque se hicieron reales. R10, R13 y R14 se reescriben para que hablen de lo que de verdad se ha construido: no hay apuestas en directo, comentarios ni moderadores. R09 incluye CoinGecko y R04 ya no usa cifras sin fuente.
- **Riesgos que se solapaban** (RTF de GoodReads, 2.3): R19 (uso abusivo de la IA) se une a R07, y R22 (pérdida de la rutina por exámenes) se une a R02. Cada uno dice ahora qué cubre y qué no, sobre todo R03 frente a R20 y R07 frente a R21. Los números R19 y R22 se quedan sin usar y **los demás no se renumeran**, para que las actas de los sprints, que citan R08, R10, R16 o R21, sigan apuntando al mismo riesgo.
- **Nueve riesgos nuevos, casi todos de incidencia baja** (R23 a R31). Varios ya han pasado alguna vez: GitHub, la herramienta de IA, las actualizaciones de dependencias, los permisos de administración, la configuración del despliegue, los enlaces rotos, la comunicación, el calendario y las historias que dependen de otra que no está en `main`.
- **Nueva sección 2.5: riesgos que ya son problemas**, con su acción inmediata. La más urgente es la clave expuesta de R18.
- **Plan RSGR completo para los 12 riesgos intolerables y altos** (sección 3), no solo para los 4 intolerables. Los medios tienen al menos una medida de reducción y un momento de revisión (3.13), y los bajos se asumen con un plan de contingencia (3.14).
- **Indicadores medibles:** tamaño máximo de un pull request, qué es «saber explicar» una parte, quién evalúa el simulacro de defensa y un disparador más estricto para la participación desigual.

## 2. Priorización de riesgos del proyecto

Se identifican los riesgos, se valora la probabilidad y la gravedad de cada uno y se combinan las tres técnicas de priorización del tema:
- el **nivel de riesgo SQAS-SEI**, que sale de cruzar probabilidad y gravedad;
- la **exposición**, que es probabilidad × gravedad, con las dos escalas de 1 a 5;
- la **tabla de riesgo ordenada**, con una línea de corte.

### 2.1 Riesgos identificados

Se ha usado como lista de comprobación el **Top 10 de Boehm** y se han revisado personal, planificación, requisitos, tecnología, servicios externos, despliegue, evaluación y uso de la IA. Tipos: **P** = de proyecto (amenaza el plan), **T** = técnico (amenaza la calidad), **N** = de negocio (amenaza la viabilidad: aprobar y aprender).

Cada descripción dice qué puede pasar y **qué consecuencia** tendría.

**29 riesgos.** No hay R19 ni R22: el 07/12 se unieron a R07 y R02 porque decían lo mismo (RTF de GoodReads, 2.3). Sus números no se reutilizan para que las actas antiguas que los citan sigan apuntando al mismo riesgo.

| ID | Riesgo | Tipo | Descripción y consecuencia | Top 10 de Boehm |
|---|---|:-:|---|---|
| R01 | Participación desigual | P | El trabajo se concentra en pocos miembros y el resto aporta poco. El proyecto depende de una o dos personas, y quien aporta menos no tiene trabajo propio que defender. | Deficiencias del personal |
| R02 | Ausencias y pérdida de ritmo | P | Una persona no puede trabajar durante varios días por exámenes, enfermedad u otras obligaciones, o el equipo entero deja de trabajar en las semanas de exámenes. Las tareas se quedan paradas y cuesta retomar el contexto. *Incluye el antiguo R22.* | Deficiencias del personal |
| R03 | Planificación poco realista | P | Se compromete en un sprint más o menos trabajo del que el equipo puede hacer y revisar, porque no se miden las horas reales. El plan deja de servir para decidir. *Este riesgo es la estimación; que la IA produzca más rápido de lo previsto es R20.* | Planificaciones y presupuestos poco realistas |
| R04 | Alcance excesivo y chapado | P | Se añaden funcionalidades que nadie ha pedido o que se alejan de la visión del producto, y lo importante queda sin terminar o sin revisar. | Chapado |
| R05 | Requisitos poco claros o cambiantes | P | Historias sin criterios comprobables, que no son historias o que se solapan con otras. Se programa algo que luego hay que rehacer o descartar. | Continua corriente de cambios en los requisitos |
| R06 | Documentación que no refleja la realidad | P | Las actas, las cifras y los estados no cuadran con lo que pasó o con el código: faltan dailies, horas o retrospectivas, o se rellenan después. Las revisiones y el profesor lo detectan y baja la nota del proyecto. | — |
| R07 | Miembros que no conocen el proyecto | N | Un miembro no sabe explicar en la defensa una parte del proyecto, del proceso o del código, sobre todo si se delegó en la IA lo que había que aprender o decidir. La defensa es individual y vale el 30 % de la nota. *Incluye el antiguo R19.* | Deficiencias del personal (formación cruzada) |
| R08 | Conflictos al integrar cambios | T | Ramas que tocan los mismos archivos, PR fusionados en otro orden o dos migraciones con el mismo número. `main` se rompe o el despliegue no arranca. | — |
| R09 | Dependencia de las API externas | T | football-data.org (partidos) o CoinGecko (precios de criptomonedas) limitan las peticiones, cambian o se caen. Sin partidos nuevos no se puede apostar, y sin un precio de menos de 15 minutos no se puede comprar (CA-70.4). | Deficiencias en componentes externos |
| R10 | Errores en la lógica del dinero | T | Cobros, devoluciones, cash-out, retos, quinielas, casino o la liga fantasy crean o pierden dinero ficticio en casos raros (doble clic, anulaciones, peticiones a la vez). Los saldos y el ranking dejan de ser fiables. | Exprimir las capacidades |
| R11 | Regresiones al ampliar | T | Una funcionalidad nueva rompe otra que ya funcionaba. Se entrega con fallos que ya estaban arreglados. | — |
| R12 | Caída del despliegue | T | Render o Neon (planes gratuitos) fallan, se quedan sin memoria, tardan en arrancar o cambian sus condiciones. La web no está disponible en una review, en una RTF o en la defensa. | Deficiencias en componentes externos |
| R13 | Fallos de seguridad | T | Huecos en las cuentas, el correo, las sesiones recordadas o los datos de otros jugadores (robo de cuenta, acceso a datos ajenos, XSS). Se pueden suplantar cuentas o ver datos que no son tuyos. | — |
| R14 | Rendimiento insuficiente | T | Las páginas más usadas (portada, ranking, fantasy) se vuelven lentas con más datos. La web se usa peor y da mala impresión en la demo. | Deficiencias en rendimiento |
| R15 | Pérdida de datos del servidor | T | Se pierden los datos de la base de datos de Neon por un error humano o del servicio. Hay que recrear los datos de demostración. | — |
| R16 | Construir algo que el Product Owner no valora | N | La ampliación no es lo que el profesor esperaba. El esfuerzo no cuenta en la nota. | Desarrollo de funciones erróneas |
| R17 | Interfaz poco usable | T | Las pantallas nuevas se ven mal en el móvil o son confusas. El usuario no encuentra lo que busca y la accesibilidad empeora. | Desarrollo erróneo del interfaz |
| R18 | Filtración de credenciales | T | La clave de la API o las contraseñas del servidor acaban en el repositorio o en capturas compartidas. Otra persona puede usarlas y gastar el cupo o entrar en el servidor. | — |
| R20 | Subestimación de la capacidad de la IA | P | La IA produce en horas lo que se planificó para semanas, y se integra más código del que el equipo puede revisar. *Es lo contrario de R03: aquí el plan se queda corto.* | Planificaciones y presupuestos poco realistas |
| R21 | Pérdida de noción de lo que la IA desarrolla | N | El código crece más deprisa de lo que el equipo lo lee. Los fallos pasan sin que nadie los vea y el proyecto no se puede mantener. *Este riesgo es el producto; no saber explicarlo en la defensa es R07.* | Deficiencias del personal |
| R23 | Dependencia de GitHub | T | GitHub o GitHub Actions se caen o se quedan sin minutos gratuitos. No se pueden fusionar PR con la CI en verde ni publicar la wiki. | Deficiencias en componentes externos |
| R24 | Dependencia de la herramienta de IA | P | La herramienta de IA se cae, llega a su límite de uso o deja de ser asequible, y no todos los miembros tienen un plan de pago. Quien no la tiene depende de otro para su parte. | Deficiencias en componentes externos |
| R25 | Actualizaciones que rompen la compilación | T | Una actualización de dependencias (Dependabot, Spring Boot, Java) cambia el comportamiento. La CI falla o el despliegue no arranca. | — |
| R26 | Permisos concentrados en una cuenta | P | El repositorio, Render y Neon dependen de una sola cuenta de administrador. Si esa persona no está, nadie puede cambiar la configuración, los secretos ni la protección de `main`. | Deficiencias del personal |
| R27 | Configuración incompleta del despliegue | T | Falta una variable de entorno o un servicio (clave de los navegadores recordados, servidor de correo). Una funcionalidad no va en producción aunque pase las pruebas. | — |
| R28 | Enlaces rotos al reorganizar la documentación | P | Se mueven o renombran archivos y los enlaces que apuntan a ellos dejan de funcionar. Un revisor no encuentra un documento. | — |
| R29 | Comunicación deficiente en el equipo | P | Los mensajes del grupo no se leen, o los cambios no se avisan. Se duplica trabajo o se pisan cambios de otro. | — |
| R30 | Cambios en el calendario o en lo que se pide | N | Cambia el número de sprints, la fecha de entrega o lo que piden las instrucciones. Lo planificado no encaja y hay que recortar. | Continua corriente de cambios en los requisitos |
| R31 | Historias que dependen de otra que no está en `main` | P | Una historia se integra o se retira y otras que dependen de ella se quedan sin su base. Funcionalidades a medias en `main` o documentación que da por hecho algo que no está. | — |

### 2.2 Análisis: probabilidad y consecuencias

La tabla SQAS-SEI original habla de meses de retraso y porcentaje de coste. Para un proyecto de un cuatrimestre se ha adaptado a sprints y a historias:

| Probabilidad | En este proyecto | | Gravedad | En este proyecto |
|---|---|---|---|---|
| **Frecuente** (5) | Pasará varias veces en el cuatrimestre | | **Catastrófica** (5) | Suspender o no poder entregar el proyecto |
| **Probable** (4) | Se espera que pase al menos una vez | | **Crítica** (4) | Más de un sprint de retraso, o quedan fuera historias Must |
| **Ocasional** (3) | Podría pasar en algún momento | | **Seria** (3) | Menos de un sprint de retraso, o quedan fuera historias Should |
| **Remota** (2) | Poco probable, aunque concebible | | **Menor** (2) | Unos días de retraso, o quedan fuera historias Could |
| **Improbable** (1) | Probabilidad casi nula | | **Despreciable** (1) | Sin impacto apreciable |

La probabilidad se valora para lo que queda de proyecto, hasta la defensa. Que un riesgo ya haya ocurrido se tiene en cuenta (si pasó, puede volver a pasar), pero lo ya ocurrido se trata como problema en la sección 2.5.

| ID | Riesgo | Probabilidad | Gravedad | Motivo |
|---|---|---|---|---|
| R01 | Participación desigual | Frecuente | Crítica | Pasó en todos los sprints (actas de los Sprints 4 y 5, defecto B-04 de la revisión interna) |
| R02 | Ausencias y pérdida de ritmo | Probable | Seria | Diciembre tiene exámenes de otras asignaturas y la entrega es el 18/12 |
| R03 | Planificación poco realista | Probable | Crítica | El Sprint 5 terminó con 8 historias más de las planificadas, adelantadas del Sprint 6; las horas reales no se apuntaron |
| R04 | Alcance excesivo y chapado | Probable | Seria | Casino, criptomonedas y mercados de predicción suman 63 puntos ajenos a la visión del producto (RTF del Taller) |
| R05 | Requisitos poco claros o cambiantes | Probable | Seria | HU-85 y HU-93 no eran historias (27/11), y HU-102 a HU-104 y HU-108 a HU-110 estaban duplicadas (07/12) |
| R06 | Documentación que no refleja la realidad | Frecuente | Seria | Las tres RTF encontraron cifras que no cuadraban, actas vacías o reconstruidas y estados desfasados |
| R07 | Miembros que no conocen el proyecto | Probable | Crítica | La defensa es el 30 % de la nota de cada uno, y el simulacro del Sprint 4 no se hizo |
| R08 | Conflictos al integrar cambios | Frecuente | Menor | Pasó el 21/11 (cinco PR en otro orden, incidente [I-01](Revisión-de-fallos#al-integrar)) y el 23/11 (dos migraciones V38); se arregló en horas |
| R09 | Dependencia de las API externas | Ocasional | Seria | Dos servicios gratuitos con límites |
| R10 | Errores en la lógica del dinero | Probable | Seria | Las nueve depuraciones del Sprint 5 encontraron casos que creaban dinero (retos, predicciones, cash-out) |
| R11 | Regresiones al ampliar | Ocasional | Seria | Hay 794 pruebas automáticas que lo detectan, pero el código crece deprisa |
| R12 | Caída del despliegue | Probable | Seria | Pasó el 25/11: Render reinició la web por pasar de 512 MB |
| R13 | Fallos de seguridad | Ocasional | Seria | La sexta depuración encontró un robo de cuenta con el cambio de correo antes de que llegara a producción |
| R14 | Rendimiento insuficiente | Ocasional | Menor | Pasó en el Sprint 5 (portada de 1 s y ranking de 3,8 s) y se arregló con índices y caché |
| R15 | Pérdida de datos del servidor | Remota | Seria | Neon permite restaurar y los datos de demostración se recrean con `DEMO_DATOS=true` |
| R16 | Algo que el Product Owner no valora | Ocasional | Crítica | La ampliación no se ha validado con él historia a historia |
| R17 | Interfaz poco usable | Ocasional | Menor | Diseño adaptado al móvil y cinco historias de accesibilidad comprobadas en la CI |
| R18 | Filtración de credenciales | Ocasional | Seria | Ya se compartió una captura con una clave visible (problema en 2.5); puede repetirse con otras capturas |
| R20 | Subestimación de la capacidad de la IA | Probable | Seria | Pasó en los Sprints 1 y 5 |
| R21 | Pérdida de noción de lo que la IA desarrolla | Frecuente | Catastrófica | El Sprint 1 se programó en dos días, el Sprint 3 se dedicó a entender el código y entre el 17 y el 22/11 entraron en `main` 37 historias (24 del Sprint 5 y 13 de los Sprints 3 y 4) |
| R23 | Dependencia de GitHub | Remota | Seria | Servicio fiable, pero toda la CI y la wiki dependen de él |
| R24 | Dependencia de la herramienta de IA | Ocasional | Seria | Casi todo el código sale de ella y no todos tienen un plan de pago |
| R25 | Actualizaciones que rompen la compilación | Ocasional | Menor | Dependabot abrió más de diez PR de actualización; ninguno rompió `main` porque la CI los comprueba |
| R26 | Permisos concentrados en una cuenta | Remota | Seria | Una sola cuenta administra el repositorio; la protección de `main` tardó en activarse (07/12) porque solo podía hacerlo esa cuenta |
| R27 | Configuración incompleta del despliegue | Ocasional | Menor | Pasó el 23/11 (despliegue sin `REMEMBER_ME_KEY`); Render sigue sin servidor de correo (decisión 0008) |
| R28 | Enlaces rotos al reorganizar la documentación | Probable | Despreciable | Pasó el 07/12, al mover las RTF a carpetas |
| R29 | Comunicación deficiente en el equipo | Ocasional | Menor | Es una acción de mejora del Sprint 4 y hay mensajes del grupo sin leer |
| R30 | Cambios en el calendario o en lo que se pide | Ocasional | Seria | Pasó: de seis sprints se pasó a cinco |
| R31 | Historias que dependen de otra que no está en `main` | Ocasional | Seria | Pasó: HU-55, base de otras historias, estuvo fuera de `main` del 06/11 al 21/11 |

### 2.3 Matriz de nivel de riesgo

| Gravedad \ Probabilidad | Frecuente | Probable | Ocasional | Remota | Improbable |
|---|---|---|---|---|---|
| **Catastrófica** | 🟥 IN · **R21** | 🟥 IN | 🟥 IN | 🟧 H | 🟨 M |
| **Crítica** | 🟥 IN · **R01** | 🟥 IN · **R03** **R07** | 🟧 H · **R16** | 🟨 M | 🟩 L |
| **Seria** | 🟧 H · **R06** | 🟧 H · **R02** **R04** **R05** **R10** **R12** **R20** | 🟨 M · R09 R11 R13 R18 R24 R30 R31 | 🟩 L · R15 R23 R26 | ⬜ T |
| **Menor** | 🟨 M · R08 | 🟨 M | 🟩 L · R14 R17 R25 R27 R29 | ⬜ T | ⬜ T |
| **Despreciable** | 🟨 M | 🟩 L · R28 | ⬜ T | ⬜ T | ⬜ T |

**IN** Intolerable: no puede obviarse su gestión · **H** Alto: controlar, supervisar y tener plan de contingencia · **M** Medio: debería controlarse · **L** Bajo: efectos asumibles · **T** Tolerable: si sucede, no importa.

### 2.4 Tabla de riesgo ordenada

| Orden | ID | Riesgo | Nivel | Exposición | Estrategia | Plan |
|---:|---|---|:-:|:-:|---|---|
| 1 | R21 | Pérdida de noción de lo que la IA desarrolla | 🟥 IN | 25 | Controlar | RSGR completo (3.1) |
| 2 | R01 | Participación desigual | 🟥 IN | 20 | Controlar | RSGR completo (3.2) |
| 3 | R03 | Planificación poco realista | 🟥 IN | 16 | Controlar | RSGR completo (3.3) |
| 4 | R07 | Miembros que no conocen el proyecto | 🟥 IN | 16 | Controlar | RSGR completo (3.4) |
| 5 | R06 | Documentación que no refleja la realidad | 🟧 H | 15 | Controlar | RSGR completo (3.5) |
| 6 | R02 | Ausencias y pérdida de ritmo | 🟧 H | 12 | Controlar | RSGR completo (3.6) |
| 7 | R04 | Alcance excesivo y chapado | 🟧 H | 12 | Evitar | RSGR completo (3.7) |
| 8 | R05 | Requisitos poco claros o cambiantes | 🟧 H | 12 | Controlar | RSGR completo (3.8) |
| 9 | R10 | Errores en la lógica del dinero | 🟧 H | 12 | Controlar | RSGR completo (3.9) |
| 10 | R12 | Caída del despliegue | 🟧 H | 12 | Controlar | RSGR completo (3.10) |
| 11 | R16 | Algo que el Product Owner no valora | 🟧 H | 12 | Controlar | RSGR completo (3.11) |
| 12 | R20 | Subestimación de la capacidad de la IA | 🟧 H | 12 | Controlar | RSGR completo (3.12) |
| | | **— Línea de corte: por encima, plan RSGR completo —** | | | | |
| 13 | R08 | Conflictos al integrar cambios | 🟨 M | 10 | Controlar | Medida de reducción (3.13) |
| 14 | R09 | Dependencia de las API externas | 🟨 M | 9 | Controlar | Medida de reducción (3.13) |
| 15 | R11 | Regresiones al ampliar | 🟨 M | 9 | Controlar | Medida de reducción (3.13) |
| 16 | R13 | Fallos de seguridad | 🟨 M | 9 | Controlar | Medida de reducción (3.13) |
| 17 | R18 | Filtración de credenciales | 🟨 M | 9 | Evitar | Medida de reducción (3.13) y problema abierto (2.5) |
| 18 | R24 | Dependencia de la herramienta de IA | 🟨 M | 9 | Controlar | Medida de reducción (3.13) |
| 19 | R30 | Cambios en el calendario o en lo que se pide | 🟨 M | 9 | Controlar | Medida de reducción (3.13) |
| 20 | R31 | Historias que dependen de otra que no está en `main` | 🟨 M | 9 | Evitar | Medida de reducción (3.13) |
| 21 | R14 | Rendimiento insuficiente | 🟩 L | 6 | Asumir | Contingencia (3.14) |
| 22 | R15 | Pérdida de datos del servidor | 🟩 L | 6 | Asumir | Contingencia (3.14) |
| 23 | R17 | Interfaz poco usable | 🟩 L | 6 | Asumir | Contingencia (3.14) |
| 24 | R23 | Dependencia de GitHub | 🟩 L | 6 | Asumir | Contingencia (3.14) |
| 25 | R25 | Actualizaciones que rompen la compilación | 🟩 L | 6 | Asumir | Contingencia (3.14) |
| 26 | R26 | Permisos concentrados en una cuenta | 🟩 L | 6 | Asumir | Contingencia (3.14) |
| 27 | R27 | Configuración incompleta del despliegue | 🟩 L | 6 | Asumir | Contingencia (3.14) |
| 28 | R29 | Comunicación deficiente en el equipo | 🟩 L | 6 | Asumir | Contingencia (3.14) |
| 29 | R28 | Enlaces rotos al reorganizar la documentación | 🟩 L | 4 | Asumir | Contingencia (3.14) |

**Decisión y regla de Pareto.** La versión anterior solo detallaba los 4 intolerables y lo justificaba con la regla de Pareto (80/20). La RTF de GoodReads comprobó que no se cumplía: esos 4 suman 77 de la exposición total, un 31 % en aquella versión. Con la valoración actual pasa lo mismo. Los 29 riesgos suman 301 de exposición: los 4 intolerables son el 26 % y los 12 intolerables y altos, el 58 %. Hacen falta también los 8 medios para pasar del 80 % (249 de 301, un 83 %). La exposición está muy repartida, así que no hay un 20 % de riesgos que concentre el 80 %.

Por eso el plan va por niveles, como pide la leyenda de la matriz:
- **Intolerables y altos (12):** plan RSGR completo, con reducción, supervisión y gestión (secciones 3.1 a 3.12).
- **Medios (8):** una medida de reducción, un disparador y un momento de revisión (sección 3.13). Con ellos, el plan cubre el 83 % de la exposición.
- **Bajos (9):** se asumen. Tienen un plan de contingencia breve por si ocurren (sección 3.14).

**Estrategias:** *evitar* (elegir una alternativa con menos riesgo), *controlar* (reducir la probabilidad o el impacto) y *asumir* (aceptar que ocurra y tener solo un plan de contingencia). No hay riesgos que *transferir*, porque no hay terceros a quienes trasladarlos.

### 2.5 Riesgos que ya son problemas

Estos riesgos ya ocurrieron. Lo ocurrido se trata aquí como problema, con su acción inmediata; en las secciones 2.1 a 2.4 solo queda la parte que todavía puede pasar.

| Riesgo | Qué pasó | Acción inmediata | Estado (7/12, salvo las líneas fechadas el 16/12) |
|---|---|---|---|
| R18 | Se compartió una captura con la clave de football-data.org visible | Cambiar la clave en football-data.org y poner la nueva en la variable `FOOTBALL_DATA_TOKEN` de Render. Responsable: quien registró la clave; lo comprueba el Scrum Master | **Abierto.** No consta que se haya cambiado. Es lo más urgente de este plan |
| R21 y R20 | Entre el 17 y el 22/11 entraron en `main` 37 historias (24 del Sprint 5 y 13 de los Sprints 3 y 4), un ritmo que deja poco tiempo para revisarlas | Antes de la defensa, cada historia del Sprint 5 la repasa alguien distinto de quien la hizo, que tiene que saber explicarla (ver 3.1 y 3.4) | En curso, con los issues de la entrega final (#186 a #198). **16/12:** ocho de los trece están cerrados (#190 a #194 y #196 a #198) y siguen abiertos #186 a #189 y #195 |
| R01 | La revisión interna (defecto B-04) señaló que el trabajo de los Sprints 4 y 5 se concentró en pocas personas. El Sprint 5 ya se planificó para repartirlo | Repartir con nombre los apartados de la memoria y los issues de la entrega final | En curso: los issues #186 a #198 están por asignar. **16/12:** ninguno de los trece tiene a nadie asignado en GitHub |
| R06 | Las RTF pidieron cuadrar cifras entre documentos y completar las actas | Los totales salen de un script que la CI comprueba en cada PR (`scripts/totales.py`). Lo que no se apuntó (dailies, horas reales) se escribe como no registrado | Corregido; falta cerrar el acta del Sprint 5 (#190). **16/12:** el issue #190 está cerrado |
| R03 y R04 | Al saber que el Sprint 5 sería el último, el equipo adelantó 8 historias previstas para el Sprint 6: se hicieron 24 de 16 planificadas | Se explica en la Sprint Review del acta del Sprint 5. Falta apuntar si el Product Owner estuvo de acuerdo | Explicado en el acta (#190) |
| R05 | HU-85 y HU-93 no eran historias, y HU-102 a HU-104 y HU-108 a HU-110 estaban duplicadas | Descartadas como huecos y sus criterios llevados a donde correspondía | Cerrado (27/11 y 07/12) |
| R08 | **Materializado.** 21/11: cinco PR fusionados en otro orden, incidente [I-01](Revisión-de-fallos#al-integrar) de la revisión de fallos. 23/11: dos PR con la migración V38 | Renumerar las migraciones y fusionar de uno en uno, esperando a la CI | Cerrado. I-01 se arregló el mismo 21/11 (#140 y #131) y su retrospectiva y las reglas nuevas entraron con el #141 |
| R10 | Las depuraciones encontraron casos que creaban dinero (retos con cuentas eliminadas, predicciones anuladas, cash-out) | Arreglados, cada uno con su prueba, y una prueba aleatoria de que el dinero siempre cuadra (`InvariantesDineroTest`) | Cerrado. **16/12:** `./mvnw verify` pasa las 794 pruebas sobre `724176a`, incluida esa. La formulación anterior de R10 (directo y cash-out difíciles) está resuelta (sección 6) |
| R12 | 25/11: Render reinició la web por pasar de 512 MB | Límites de memoria de Java en el `Dockerfile` (medido en local: de unos 640 MB a unos 430 MB) | Falta comprobarlo en Render |
| R27 | 23/11: un despliegue sin `REMEMBER_ME_KEY`. Render no tiene servidor de correo | La aplicación arranca sin la clave y lo avisa. Registro sin correo mientras no haya servidor ([decisión 0008](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/decisiones/0008-registro-sin-servidor-de-correo.md)) | Falta configurar el correo |
| R28 | 07/12: al mover las RTF a carpetas, los enlaces del índice dejaron de funcionar | Arreglar los enlaces de `docs/RTFs/README.md` | **Cerrado (16/12):** los once enlaces a archivos de ese índice resuelven |
| R31 | HU-55 se quitó de `main` el 06/11 y otras historias que dependían de ella siguieron dentro | Volvió el 21/11 (#131) | Cerrado |

## 3. Reducción, supervisión y gestión del riesgo

El plan de **Reducción, Supervisión y Gestión del Riesgo (RSGR)** define tres cosas para cada riesgo que se trata:
- **Reducción:** los pasos para que no ocurra o, si ocurre, haga menos daño.
- **Supervisión:** cómo se sabe si se está haciendo real y si los pasos de reducción se cumplen. Incluye un **disparador**: la señal concreta que activa la gestión.
- **Gestión:** el plan de contingencia que se aplica si el riesgo se hace real.

Las secciones 3.1 a 3.12 son los 12 riesgos intolerables y altos. La 3.13 son los medios y la 3.14, los bajos.

### 3.1 R21 · Pérdida de noción de lo que la IA desarrolla 🟥 IN

**Probabilidad:** frecuente · **Gravedad:** catastrófica · **Exposición:** 25 · **Estrategia:** controlar · **Responsable:** todo el equipo; el Scrum Master hace el seguimiento

**Qué cubre:** que el equipo no entienda el código que hay en `main` y no pueda mantenerlo ni encontrar sus fallos. No saber explicarlo en la defensa es R07.

#### 3.1.1 Reducción
- Nada entra en `main` sin un pull request revisado y aprobado por un miembro que no lo haya generado. Quien lo aprueba tiene que poder explicarlo, en el sentido de la supervisión (3.1.2). Desde el 07/12, GitHub lo impone con la protección de `main`.
- **Tamaño máximo de un pull request: 400 líneas de código cambiadas**, sin contar pruebas ni documentación. Al ritmo de revisión medido (138 líneas por hora) son unas tres horas, una sesión de revisión. Una historia más grande se divide en varios PR.
- **Tiempo reservado para revisar:** al planificar un sprint, una tercera parte de las horas del equipo es para revisar. Revisar es lo que más pesa en las horas con IA (111 de 180 en las historias hechas).
- Quien abre el pull request explica con sus palabras qué cambia y por qué, en la plantilla del PR.
- La IA no decide qué se construye: solo se programan historias del Product Backlog con criterios de aceptación.

#### 3.1.2 Supervisión
- **Indicadores:** pull requests fusionados sin la aprobación de otro miembro, pull requests de más de 400 líneas de código, y funcionalidades de `main` que nadie sabe explicar.
- **Qué es «saber explicar» una parte:** en dos minutos y sin mirar el código ni preguntar a la IA, decir qué hace, por qué se hizo así y qué prueba comprueba que funciona.
- **Disparador:** se fusiona un pull request sin la aprobación de otro miembro, o en la review alguien no sabe explicar una funcionalidad de `main` en el sentido de arriba.

#### 3.1.3 Gestión
- Se paran las funcionalidades nuevas hasta revisar lo pendiente, como se hizo en el Sprint 3.
- Lo que nadie entienda no se fusiona. Si ya está en `main`, se revisa en pareja o se revierte.
- Sesión de lectura en parejas del código afectado; lo aprendido se apunta en el resumen del código (`docs/ResumenCodigo.md`).

### 3.2 R01 · Participación desigual 🟥 IN

**Probabilidad:** frecuente · **Gravedad:** crítica · **Exposición:** 20 · **Estrategia:** controlar · **Responsable:** Scrum Master

#### 3.2.1 Reducción
- Las historias y los issues se reparten en la Sprint Planning con nombre y apellidos, y en GitHub cada issue tiene a alguien asignado.
- Cada miembro abre al menos un pull request por sprint, y otra persona se lo revisa.
- Como mucho una tarea en curso por persona.
- Programación en pareja en las historias grandes, juntando a quien más ha aportado con quien menos.

#### 3.2.2 Supervisión
- **Indicadores:** pull requests fusionados y horas apuntadas por persona en cada sprint (pestaña *Insights* de GitHub y acta del sprint).
- **Disparador:** un miembro termina el sprint sin ningún pull request fusionado, o una sola persona hace más del **35 %** del trabajo del sprint. Con cinco personas, el reparto igual sería el 20 %.

#### 3.2.3 Gestión
- En la daily, sus tareas se reasignan a otra persona, que las hace en pareja con quien las tenía.
- En la retrospectiva se habla abiertamente y se acuerda una acción concreta.
- Si se repite dos sprints seguidos, se comunica al Product Owner, porque la nota del proyecto es individual.

### 3.3 R03 · Planificación poco realista 🟥 IN

**Probabilidad:** probable · **Gravedad:** crítica · **Exposición:** 16 · **Estrategia:** controlar · **Responsable:** Scrum Master

**Qué cubre:** que la estimación no se parezca a lo que pasa, en cualquier sentido, por no medir. Que la IA produzca más de lo previsto es R20.

#### 3.3.1 Reducción
- Estimar entre todos (Planning Poker), en puntos de la escala de Fibonacci.
- Calcular la capacidad con las horas que puede dedicar cada uno, y descontar los exámenes.
- Planificar con las horas estimadas de cada historia, no con la velocidad del Sprint 1 ([métricas](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/scrum/metricas.md)).
- Apuntar las horas reales de cada tarea al cerrarla, aunque sean aproximadas.
- Comparar al final de cada sprint las horas reales con las estimadas y ajustar el siguiente.

#### 3.3.2 Supervisión
- **Indicadores:** burndown actualizado en cada daily; horas reales frente a las estimadas; historias integradas frente a las planificadas.
- **Disparador:** a mitad de sprint está hecho menos del 40 % de lo comprometido, las horas reales superan en más de un 50 % a las estimadas, o el sprint termina con más de un 50 % de historias fuera de lo planificado.

#### 3.3.3 Gestión
- Recortar el alcance según MoSCoW: primero las Could y luego las Should.
- Las historias sin terminar vuelven al Product Backlog.
- Si entra trabajo no planificado, se apunta en el acta quién lo decidió y por qué, y se consulta con el Product Owner.

### 3.4 R07 · Miembros que no conocen el proyecto 🟥 IN

**Probabilidad:** probable · **Gravedad:** crítica · **Exposición:** 16 · **Estrategia:** controlar · **Responsable:** el Scrum Master convoca; cada miembro responde de su preparación

**Qué cubre:** la defensa individual. Desde el 07/12 incluye el antiguo R19 (delegar en la IA lo que había que aprender o decidir), que tiene la misma consecuencia. Que el código no se entienda para mantenerlo es R21.

#### 3.4.1 Reducción
- Formación cruzada: cada pull request lo revisa alguien que no lo ha hecho (ver R21).
- En la Sprint Review, cada responsable explica su parte a los demás.
- Las decisiones (qué se construye, cómo se estima, qué riesgos se aceptan) las toma el equipo, no la IA. Lo que la IA redacta se revisa y se firma en el acta.
- Usar como material de estudio la wiki, el resumen del código, las RTF y la guía del proyecto.

#### 3.4.2 Supervisión
- **Simulacro de defensa:** lo convoca el Scrum Master. Cada miembro explica en dos minutos una parte que no ha programado y responde a una pregunta. Lo evalúa otro miembro con el criterio de «saber explicar» de R21 (3.1.2).
- **Aprobado:** explica la parte y responde a la pregunta sin mirar el código ni la IA.
- **Disparador:** alguien no aprueba el simulacro, o en una review no sabe explicar la arquitectura, el proceso o una parte que no es la suya.

#### 3.4.3 Gestión
- **En la semana siguiente al simulacro**, no al final del proyecto: sesión de repaso en pareja con quien hizo esa parte, centrada en lo que pregunta la defensa (proceso, requisitos, planificación, riesgos y pruebas). Después se repite su parte del simulacro.

### 3.5 R06 · Documentación que no refleja la realidad 🟧 H

**Probabilidad:** frecuente · **Gravedad:** seria · **Exposición:** 15 · **Estrategia:** controlar · **Responsable:** Scrum Master

#### 3.5.1 Reducción
- Las actas se escriben en la reunión o el mismo día, no al final del sprint.
- Las cifras (historias, criterios, pruebas, puntos) salen de un único sitio: `scripts/totales.py` las calcula y la CI comprueba en cada PR que [totales.md](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/requisitos/totales.md) está al día y que la trazabilidad cita pruebas que existen. Los demás documentos enlazan allí.
- Lo que no se apuntó se escribe como «no registrado»: nunca se reconstruye ni se inventa.

#### 3.5.2 Supervisión
- **Indicadores:** apartados vacíos o con `_fecha_` en las actas, y diferencias entre las cifras de los documentos.
- **Disparador:** una revisión (review, RTF o compañero) encuentra cifras que no cuadran, huecos en un acta o identificadores repetidos.

#### 3.5.3 Gestión
- Antes de la siguiente entrega, una persona repasa todas las cifras contra el documento de historias, que es la fuente, y los estados contra el código.
- Los huecos de las actas se rellenan con lo que se pueda comprobar (Git, PR). Lo que no, se indica como no registrado.

### 3.6 R02 · Ausencias y pérdida de ritmo 🟧 H

**Probabilidad:** probable · **Gravedad:** seria · **Exposición:** 12 · **Estrategia:** controlar · **Responsable:** Scrum Master

**Qué cubre:** que una persona falte, o que el equipo entero pare en las semanas de exámenes (el antiguo R22).

#### 3.6.1 Reducción
- En cada Sprint Planning se apuntan los exámenes y ausencias previstas de todos, y la capacidad se calcula sin esas horas.
- Ninguna tarea depende de una sola persona sin que otra sepa cómo va: el estado queda en el issue o en el PR.
- En semanas de exámenes se planifican tareas pequeñas y se mantiene una daily corta por el chat.

#### 3.6.2 Supervisión
- **Indicadores:** días sin actividad de cada miembro en el repositorio y en el chat.
- **Disparador:** un miembro avisa de que no podrá trabajar en una semana o más, o no responde en el chat del grupo durante tres días de trabajo.

#### 3.6.3 Gestión
- Sus tareas se reasignan en la daily a otra persona, que las hace con él en cuanto vuelve.
- Se quitan del sprint las historias de menor prioridad hasta que la capacidad cuadre.
- Al volver, recibe un resumen de lo que ha cambiado.

### 3.7 R04 · Alcance excesivo y chapado 🟧 H

**Probabilidad:** probable · **Gravedad:** seria · **Exposición:** 12 · **Estrategia:** evitar · **Responsable:** Product Owner y Scrum Master

#### 3.7.1 Reducción
- Solo se programa lo que está en el Product Backlog, ordenado por el Product Owner.
- Antes de añadir una funcionalidad grande, se comprueba que encaja con la [visión del producto](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/requisitos/vision.md).
- Desde el cierre del Sprint 5, alcance congelado: solo se arregla, se prueba y se documenta.

#### 3.7.2 Supervisión
- **Indicadores:** puntos integrados fuera de lo planificado y puntos en módulos que no están en la visión.
- **Disparador:** a mitad de sprint queda más de la mitad del Sprint Backlog, o se empieza una funcionalidad que no está en el Product Backlog.

#### 3.7.3 Gestión
- Se congela el alcance: solo se termina y se arregla lo empezado.
- Lo que no esté en el backlog vuelve a él como propuesta para que lo ordene el Product Owner, y las filas de menor prioridad bajan a Could o Won't.

### 3.8 R05 · Requisitos poco claros o cambiantes 🟧 H

**Probabilidad:** probable · **Gravedad:** seria · **Exposición:** 12 · **Estrategia:** controlar · **Responsable:** autor de la historia

#### 3.8.1 Reducción
- Toda historia sigue *Como… quiero… para…* con un actor de los definidos, y sus criterios, *Dado / Cuando / Entonces* con valores concretos.
- Antes de aceptarla, se comprueba INVEST ([invest.md](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/requisitos/invest.md)) y que no repita otra historia.
- Lo que no es una historia (rendimiento, seguridad, aspecto) se escribe como requisito no funcional.

#### 3.8.2 Supervisión
- **Indicadores:** historias sin criterios comprobables o sin estimar, y solapamientos señalados en las revisiones.
- **Disparador:** una historia no tiene criterios comprobables, o una revisión (del Product Owner o una RTF) dice que no es una historia o que repite otra.

#### 3.8.3 Gestión
- No se programa hasta reescribirla y validarla con el Product Owner.
- Si no es una historia o está duplicada, se descarta y se deja su hueco, sin cambiar la numeración. Lo que tenga de nuevo pasa a la historia que la cubre o a un requisito no funcional.

### 3.9 R10 · Errores en la lógica del dinero 🟧 H

**Probabilidad:** probable · **Gravedad:** seria · **Exposición:** 12 · **Estrategia:** controlar · **Responsable:** autor del PR y revisor

#### 3.9.1 Reducción
- Todo cambio que mueve saldo lleva pruebas de los casos raros: doble clic, dos peticiones a la vez, anulación, cuenta eliminada.
- La prueba aleatoria de que el dinero siempre cuadra se ejecuta en cada PR.
- Los cobros se hacen en una sola transacción, que se cobra entera o no se cobra.

#### 3.9.2 Supervisión
- **Indicadores:** fallos de dinero encontrados en las depuraciones y en las revisiones.
- **Disparador:** la prueba de que el dinero cuadra falla, o alguien encuentra un saldo que no cuadra con sus movimientos.

#### 3.9.3 Gestión
- Se desactiva la funcionalidad afectada desde Gestión mientras se arregla, si se puede.
- Se arregla con una prueba que falle antes del arreglo y se revisan los movimientos afectados.

### 3.10 R12 · Caída del despliegue 🟧 H

**Probabilidad:** probable · **Gravedad:** seria · **Exposición:** 12 · **Estrategia:** controlar · **Responsable:** quien administra Render

#### 3.10.1 Reducción
- La propia aplicación se visita cada 10 minutos para que Render no la apague. El flujo `vigilancia.yml` abre un issue si la web deja de responder, siempre que la variable `URL_PUBLICA` esté configurada en GitHub.
- La memoria de Java está ajustada a los 512 MB del plan gratuito.
- Antes de cada review, RTF o defensa se abre la web y se comprueba que arranca.

#### 3.10.2 Supervisión
- **Indicadores:** avisos de caída y reinicios por memoria en el panel de Render.
- **Disparador:** la web no responde, o Render la reinicia más de una vez en un día.

#### 3.10.3 Gestión
- Se enseña la aplicación en local, con los datos de demostración (`DEMO_DATOS=true`), y se lleva un vídeo grabado de respaldo para la defensa.
- Se revisan los registros de Render y se corrige la causa.

### 3.11 R16 · Algo que el Product Owner no valora 🟧 H

**Probabilidad:** ocasional · **Gravedad:** crítica · **Exposición:** 12 · **Estrategia:** controlar · **Responsable:** Product Owner y Scrum Master

#### 3.11.1 Reducción
- Las ampliaciones se enseñan al Product Owner antes de programarlas.
- En cada review se le pide que acepte o rechace cada historia, y se apunta.

#### 3.11.2 Supervisión
- **Indicadores:** historias integradas sin aceptación del Product Owner.
- **Disparador:** en la review, el Product Owner no acepta una historia o pide quitarla.

#### 3.11.3 Gestión
- Se quita o se cambia según lo que diga, sin invertir más tiempo en ella, y se reordena el backlog con él.

### 3.12 R20 · Subestimación de la capacidad de la IA 🟧 H

**Probabilidad:** probable · **Gravedad:** seria · **Exposición:** 12 · **Estrategia:** controlar · **Responsable:** Scrum Master

**Qué cubre:** que la IA produzca más rápido de lo planificado y se acumule código sin revisar. Si el plan se queda largo por otros motivos, es R03.

#### 3.12.1 Reducción
- Se planifica con las horas de revisión, no con las de escribir el código: lo que limita es lo que el equipo puede leer (R21).
- El tiempo que sobra se usa para revisar, probar y documentar, no para añadir funcionalidades.

#### 3.12.2 Supervisión
- **Indicadores:** historias integradas frente a planificadas y líneas integradas frente a revisadas.
- **Disparador:** el sprint termina su backlog mucho antes de lo planificado, o las horas reales son menos de la mitad de las estimadas.

#### 3.12.3 Gestión
- No se añaden historias al sprint. Se aplica la gestión de R21 (3.1.3) a lo ya integrado.
- En la siguiente planning se recalcula la estimación con las horas reales.

### 3.13 Riesgos medios: medida de reducción y revisión 🟨 M

La matriz pide para el nivel medio que «debería controlarse». Cada uno tiene al menos una medida de reducción, un disparador y un momento en el que se revisa.

| ID | Riesgo | Medida de reducción | Disparador | Gestión | Se revisa |
|---|---|---|---|---|---|
| R08 | Conflictos al integrar | Un PR cada vez, sin PR apilados; comprobar el número de la migración justo antes de fusionar | La CI de `main` falla después de una fusión, o dos PR traen la misma migración | Renumerar o revertir el último PR y volver a fusionar de uno en uno | En cada fusión |
| R09 | Dependencia de las API externas | La aplicación funciona sin las API: los partidos se pueden cargar a mano y los datos de demostración no dependen de ellas | Una API devuelve errores o deja de actualizar durante un día | Cargar los partidos a mano. Sin un precio reciente, la compra de criptomonedas se bloquea sola (CA-70.4) hasta que vuelva | Antes de cada demo |
| R11 | Regresiones al ampliar | Cada fallo arreglado deja una prueba que falla sin el arreglo; la CI pasa las 794 pruebas con H2 y con PostgreSQL | Una prueba que pasaba empieza a fallar | No se fusiona hasta que vuelva a pasar | En cada PR |
| R13 | Fallos de seguridad | Revisar con especial cuidado los PR que tocan cuentas, correo o sesiones; cabeceras de seguridad y límite de peticiones | Alguien puede ver o cambiar datos que no son suyos | Arreglo inmediato con su prueba; si está en producción, se invalidan las sesiones | En cada PR de cuentas |
| R18 | Filtración de credenciales | Las claves van solo en variables de entorno; se revisa cada captura antes de compartirla | Una clave aparece en un archivo, un commit o una captura | Cambiar la clave enseguida (ver 2.5) | Antes de compartir capturas |
| R24 | Dependencia de la herramienta de IA | Cada tarea la puede continuar alguien sin IA de pago: el estado y las decisiones quedan en el issue o en el PR, no en una conversación con la IA | Alguien no puede seguir su parte porque se queda sin la IA | Reasignar la parte o hacerla en pareja con quien tenga la herramienta | En cada planning |
| R30 | Cambios en el calendario | Comprobar las instrucciones de la asignatura al empezar cada sprint | Cambia una fecha o lo que se pide | Replanificar con el Product Owner y recortar por MoSCoW | En cada planning |
| R31 | Historias que dependen de otra que no está en `main` | Las dependencias se apuntan en la ficha de la historia; no se retira de `main` una historia sin mirar cuáles dependen de ella | Una historia se retira o falla y otra integrada la necesita | Retirar también las dependientes o volver a integrar la base | En cada fusión o reversión |

### 3.14 Riesgos bajos: se asumen 🟩 L

| ID | Riesgo | Plan de contingencia si ocurre |
|---|---|---|
| R14 | Rendimiento insuficiente | Medir la página lenta, añadir el índice o la caché que falte y comprobar el número de consultas con su prueba |
| R15 | Pérdida de datos del servidor | Restaurar desde Neon o recrear los datos de demostración con `DEMO_DATOS=true` |
| R17 | Interfaz poco usable | Arreglarlo y añadirlo a la comprobación de accesibilidad de la CI |
| R23 | Dependencia de GitHub | Ejecutar las pruebas en local (`./mvnw verify`) y fusionar cuando vuelva; la wiki también está en `docs/wiki` |
| R25 | Actualizaciones que rompen la compilación | No fusionar la actualización hasta que la CI pase; si ya está en `main`, revertirla |
| R26 | Permisos concentrados en una cuenta | Dar permisos de administración a un segundo miembro y apuntar dónde está cada secreto (nunca su valor) |
| R27 | Configuración incompleta del despliegue | Comprobar la lista de variables de [Ejecutar y desplegar](Ejecutar-y-desplegar) y añadir la que falte |
| R28 | Enlaces rotos | Buscar en el repositorio los enlaces al archivo movido y arreglarlos en el mismo PR |
| R29 | Comunicación deficiente | Avisar en el chat de cada PR que toca algo compartido y repasar en la daily lo que haya cambiado |

## 4. Planificación temporal

Lo que se hizo en cada sprint y lo que queda hasta la entrega. Todos los riesgos intolerables, altos y medios aparecen al menos en una fila. Las acciones continuas (revisión de cada pull request, un pull request por persona y sprint, actas al día) se hacen siempre.

| Cuándo | Acciones | Riesgos |
|---|---|---|
| **Cierre del Sprint 3** (hasta el 3/11) | Se aprobó la versión del 1/11. Se acordaron las reglas de revisión: ningún pull request sin revisar y uno por historia | R21, R07, R02 |
| **Sprint 4** (4/11 – 17/11) | Se planificó en horas y se comparó con lo real (35,3 h frente a 32 h). El simulacro de defensa se sustituyó por preparar la presentación entre todos | R21, R20, R03, R07, R16, R10 |
| **Sprint 5** (18/11 – 1/12) | Nueve depuraciones y dos optimizaciones. Tres RTF. Plan de contingencia de los altos y seguimiento centralizado (27/11) | R10, R11, R13, R14, R08, R12, R06, R05, R04 |
| **Cierre del proyecto** (2/12 – 14/12) | Cambiar la clave expuesta. Repartir con nombre los issues de la entrega final. Cerrar el acta del Sprint 5 sin inventar datos. Simulacro de defensa con el criterio de 3.4.2. Comprobar el despliegue en Render. Alcance congelado | R18, R01, R06, R03, R07, R21, R12, R04, R20, R24, R31 |
| **Memoria y entrega** (11/12 – 18/12) | Memoria escrita por todos, con lo que salió mal. CI de `main` en verde, etiqueta `v1.0` y release. Ensayo de la demo y repaso en parejas de lo que no se aprobó en el simulacro | R07, R12, R09, R30, R16, R08, R11, R05, R13, R02 |

**Monitorización continua:**
- **En cada daily:** el Scrum Master repasa los intolerables y altos: ¿alguno se está haciendo real?
- **En cada retrospectiva:** se vuelven a valorar todos los riesgos, se comprueba que los pasos de reducción se cumplen y se añaden los nuevos.
- **Registro:** cada revisión deja una línea en el acta del sprint con los riesgos que suben, bajan o se han hecho reales y la acción tomada, y se copia en la sección 6 de esta página.

## 5. Resumen

- **29 riesgos:** 4 intolerables, 8 altos, 8 medios y 9 bajos. R19 y R22 se unieron a R07 y R02.
- **Los 12 intolerables y altos tienen plan RSGR completo**, los 8 medios una medida de reducción y los 9 bajos un plan de contingencia. Así el plan cubre el 83 % de la exposición: la regla de Pareto no se cumple, porque el riesgo está muy repartido.
- **Lo más urgente es un problema, no un riesgo:** la clave de la API que se vio en una captura (R18) hay que cambiarla ya.
- **El riesgo más grave sigue siendo R21, la pérdida de noción de lo que la IA desarrolla.** El reto ya no es producir código, sino entenderlo, revisarlo y explicarlo. Por eso esta versión fija un tamaño máximo de PR, reserva tiempo para revisar y define qué es «saber explicar».
- **Hay riesgos técnicos altos:** R10 (errores en la lógica del dinero) y R12 (caída del despliegue) se hicieron reales en el Sprint 5. El resto de los técnicos son medios o bajos gracias a las pruebas automáticas y la integración continua.
- **Los riesgos nuevos son casi todos de incidencia baja** y salen de cosas que ya pasaron o que señalaron las RTF: GitHub, la herramienta de IA, las actualizaciones, los permisos, la configuración del despliegue, los enlaces, la comunicación, el calendario y las dependencias entre historias.

## 6. Seguimiento de los riesgos

Lo que se ha apuntado en las retrospectivas y en las actas de cada sprint, reunido aquí. Las actas siguen teniendo su apartado «Seguimiento de riesgos»; esta tabla es el registro completo.

| Sprint | Riesgo | Cambio | Por qué | Acción |
|---|---|---|---|---|
| 3 | R19 · Uso abusivo de la IA (hoy parte de R07) | Se hizo real | El ritmo de los dos primeros sprints solo era posible programando casi todo con IA, y en la review se vio que no seguía la metodología Scrum ([acta](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/scrum/sprints/sprint-3.md)) | Se reduce el número de historias por sprint, se comenta el código para saber qué ha hecho la IA y el objetivo del sprint es que cada miembro sepa explicar un paquete |
| 3 | R21 · Pérdida de noción de lo que la IA desarrolla | Se hizo real | Igual que el anterior: el código iba por delante de lo que el equipo entendía | Plan RSGR de la sección 3.1, aprobado al cerrar el sprint |
| 4 | R21 · Pérdida de noción de lo que la IA desarrolla | Sube | Se programaron con IA 11 historias nuevas, unas 4.500 líneas | No se suben sin la revisión de otro miembro que sepa explicarlas |
| 4 | R01 · Participación desigual | Sube | El trabajo del sprint lo hicieron 2 o 3 personas | Repartir entre los cinco la revisión de los pull requests de código |
| 4 | R16 · Algo que el Product Owner no valora | Sube | Se escribieron historias de ampliación sin consultarlo antes con el Product Owner | Enseñárselas en la review del 17/11; si alguna no la acepta, se quita o se cambia |
| 4 | R07 · Miembros que no conocen el proyecto | Sin cambio | El simulacro de defensa no se hizo: se sustituyó por preparar la presentación entre todos ([acta](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/scrum/sprints/sprint-4.md)) | Hacer el simulacro antes de la defensa, con el criterio de la sección 3.4.2 |
| 4 | R10 · Directo y cash-out difíciles (hoy, errores en la lógica del dinero) | Baja | El cash-out (HU-75) se programa sin apuestas en directo | — |
| 4 | R06 · Documentación que no refleja la realidad | Baja | Se corrigieron las actas y las cifras que no cuadraban | Mantener el acta al día en cada daily |
| 4 | R03 · Planificación poco realista | Baja | La planificación en horas se cumplió | Seguir planificando en horas |
| 5 | R08 · Conflictos al integrar cambios | Se hizo real (materializado) | El 21/11 se fusionaron cinco PR en otro orden: el baccarat no llegó a `main` y su migración quedó detrás de otra ya aplicada ([I-01](Revisión-de-fallos#al-integrar)). El 23/11 dos PR traían la migración V38 | Un PR cada vez, sin PR apilados, y revisar el número de la migración justo antes de fusionar |
| 5 | R12 · Caída del despliegue | Se hizo real | El 25/11 Render reinició la web por pasar de los 512 MB de memoria: Java tenía permitido usar más de lo que da el plan gratuito | Límites de memoria de Java ajustados en el `Dockerfile` el 28/11 (medido en local: de unos 640 MB a unos 430 MB con carga). Falta comprobarlo en el siguiente despliegue |
| 5 | R05 · Requisitos poco claros o cambiantes | Se hizo real | El 27/11 se vio que HU-85 y HU-93 no eran historias de usuario | Se descartaron sin cambiar la numeración; lo que pedía HU-85 pasó a requisito no funcional ([RNF-01](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/requisitos/requisitos-no-funcionales.md)) |
| 5 | R06 · Documentación que no refleja la realidad | Se hizo real | La RTF del 27/11 encontró totales que no cuadraban, puntos fuera de la escala, historias sin fila en el backlog, una tabla de riesgos contradictoria y huecos en las actas ([acta y seguimiento](https://github.com/riverri/Better-Web-de-Apuestas/tree/main/docs/RTFs)) | Corregido en el repositorio el 27/11 (ver el seguimiento de la RTF); lo que depende de reuniones lo completa el equipo |
| 5 | R10 · Errores en la lógica del dinero | Se hizo real | Las depuraciones encontraron casos que creaban dinero: corregir un reto con una cuenta eliminada, anular predicciones, cobrar y apostar a la vez | Cada caso arreglado con su prueba, y una prueba aleatoria de que el dinero siempre cuadra |
| 5 | R03 y R20 · Planificación y capacidad de la IA | Se hizo real | Al saber que sería el último sprint, se adelantaron 8 historias del Sprint 6: se hicieron 24 de 16 planificadas | Se explica en el acta; planificar con las horas de revisión (3.12) |
| 5 | R31 · Historias que dependen de otra que no está en `main` | Se hizo real | HU-55, base de otras historias, estuvo fuera de `main` del 06/11 al 21/11 | Volvió el 21/11; no se retira una historia sin mirar cuáles dependen de ella |
| 5 | R27 · Configuración incompleta del despliegue | Se hizo real | Un despliegue sin `REMEMBER_ME_KEY` (23/11) y Render sin servidor de correo | La aplicación arranca sin la clave; registro sin correo mientras no haya servidor (decisión 0008) |
| Cierre (7/12) | Todos | Nueva valoración | Versión del 7/12, con lo que señalaron las RTF del Taller, la interna y la de GoodReads | R19 se une a R07 y R22 a R02; nueve riesgos nuevos (R23 a R31); plan RSGR completo para los 12 intolerables y altos; problemas en la sección 2.5 |
| Cierre (7/12) | R05 · Requisitos poco claros o cambiantes | Se hizo real | HU-102 a HU-104 repetían HU-75 y HU-108 a HU-110 repetían HU-51 (RTF de GoodReads) | Descartadas como huecos; lo que añadían HU-103 y HU-104 pasa a CA-75.5 a CA-75.7 |
| Cierre (7/12) | R21 · Pérdida de noción de lo que la IA desarrolla | Baja | Entre el 30/11 y el 07/12 entraron 14 commits directos en `main`, sin PR. El 07/12 se activó la protección de `main`: GitHub ya exige un PR con la CI en verde y la aprobación de otro miembro, también a los administradores | El primer paso de reducción de R21 (3.1.1) lo impone ya GitHub |
| Cierre (7/12) | R28 · Enlaces rotos | Se hizo real | Al mover las RTF a carpetas, los enlaces del índice dejaron de funcionar | Arreglar los enlaces de `docs/RTFs/README.md` |
| Cierre (16/12) | R10 · Directo y cash-out difíciles (formulación del 1/11) | Resuelto | El cash-out (HU-75) está en `main` desde el 20 y el 21/11 (#128 y #138), sin apuestas en directo: no hay ninguna historia que las pida. Sus siete criterios figuran con prueba automática en la [matriz de trazabilidad](https://github.com/riverri/Better-Web-de-Apuestas/blob/main/docs/requisitos/trazabilidad.md) (`CashOutYBloqueoLigaWebTest`), y los dos fallos del cash-out que encontró la revisión (#134 y #135) se cerraron el 21/11 | Ninguna. El número R10 sigue en uso desde el 07/12 para los errores en la lógica del dinero (3.9), que continúa como riesgo alto |
| Cierre (16/12) | R08 · Conflictos al integrar cambios | Sin cambio | Los dos casos (21/11 y 23/11) están cerrados y no consta otro en la [revisión de fallos](Revisión-de-fallos#al-integrar). Desde el 07/12 la protección de `main` exige un PR con la CI en verde y una aprobación | Mantener la regla de un PR cada vez (3.13) hasta la entrega |
| Cierre (16/12) | R28 · Enlaces rotos | Cerrado el problema | Los once enlaces a archivos de `docs/RTFs/README.md` resuelven | — |
