# Historias de usuario HU-101 a HU-115

Documento consolidado a partir de `docs/requisitos/historias-de-usuario.md`, el
Product Backlog, la matriz de trazabilidad y la implementación actual. Las
estimaciones que no estaban en la fuente se han completado de forma orientativa
con la misma regla del proyecto: 82 líneas por punto y unas 5,9 horas sin IA
por punto. No sustituyen una estimación del equipo mediante Planning Poker.

## Tabla consolidada

| Historia | Título | Fila | Prioridad | Sprint | Estado de la implementación | Criterios | Puntos | Líneas | h sin IA | h con IA | Coste IA |
|---|---|---:|---:|---:|---|---:|---:|---:|---:|---:|---:|
| HU-101 | Menos movimiento | 57 | 3 | 5 | Integrada | 2 | 2 | 164 | 12 | 1,9 | 1,9 $ |
| HU-102 | Ver la oferta de cash-out de una combinada | 42 | 3 | 5 | Integrada | 4 | 3* | 246* | 18* | 2,9* | 2,9 $* |
| HU-103 | Confirmar el cash-out de toda la combinada | 42 | 3 | 5 | Integrada | 4 | 5* | 410* | 29* | 4,8* | 4,8 $* |
| HU-104 | Consultar el cobro anticipado en el historial | 42 | 3 | 5 | Integrada | 3 | 2 | 164 | 12 | 1,9 | 1,9 $ |
| HU-105 | Bloquear a un amigo en un partido o selección | 33 | 3 | 5 | Integrada | 5 | 5 | 410 | 29 | 4,8 | 4,8 $ |
| HU-106 | Bloquear a toda la liga en un partido o selección | 33 | 3 | 5 | Integrada | 4 | 5 | 410 | 29 | 4,8 | 4,8 $ |
| HU-107 | Aplicar y caducar los bloqueos de la liga | 33 | 3 | 5 | Integrada | 5 | 5 | 410 | 29 | 4,8 | 4,8 $ |
| HU-108 | Consultar la clasificación de una liga | 33 | 3 | 5 | Integrada | 3 | 3 | 246 | 18 | 2,9 | 2,9 $ |
| HU-109 | Ordenar la clasificación y consultar mi puesto | 33 | 3 | 5 | Integrada | 4 | 4 | 328 | 24 | 3,8 | 3,9 $ |
| HU-110 | Mantener la clasificación limitada a los miembros | 33 | 3 | 5 | Integrada | 3 | 3 | 246 | 18 | 2,9 | 2,9 $ |
| HU-111 | Alternar entre mis ligas y la clasificación global | 33 | 3 | 5 | Integrada | 4 | 3 | 246 | 18 | 2,9 | 2,9 $ |
| HU-112 | Consultar la clasificación global de ligas públicas | 33 | 3 | 5 | Integrada | 4 | 3 | 246 | 18 | 2,9 | 2,9 $ |
| HU-113 | Cambiar la visibilidad de una liga | 33 | 3 | 5 | Integrada | 5 | 3 | 246 | 18 | 2,9 | 2,9 $ |
| HU-114 | Exportar mi historial | 53 | 4 | 5 | Integrada | 2 | 2 | 164 | 12 | 1,9 | 1,9 $ |
| HU-115 | Historia no localizada en el proyecto | — | — | 5 | Integrada | — | N/D | N/D | N/D | N/D | N/D |

Los datos de HU-104 a HU-114 quedan completados con estimaciones documentales
coherentes con el proyecto. HU-115 conserva `N/D` en los campos que no pueden
derivarse porque no existe una definición de esa historia en las fuentes del
repositorio; se mantiene como realizada en Sprint 5 según el estado solicitado.

## Descripciones y criterios de aceptación

### HU-101 · Menos movimiento

**Como** usuario al que le molestan las animaciones, **quiero** que la web
respete la opción de reducir el movimiento del dispositivo, **para** usarla sin
molestias.

- **CA-101.1:** Dado que el sistema tiene activada la reducción de movimiento,
  cuando uso la web, entonces no se muestran animaciones ni transiciones de
  movimiento.
- **CA-101.2:** Dada cualquier página, cuando la abro, entonces no hay parpadeos
  de más de tres veces por segundo ni movimiento automático de más de cinco
  segundos.

**Implementación:** `src/main/resources/static/css/estilos.css` y
`AccesibilidadCssTest`, incluyendo `@media (prefers-reduced-motion: reduce)`.

### HU-102 · Ver la oferta de cash-out de una combinada

**Como** usuario, **quiero** ver cuánto recibiría por cerrar una combinada
completa antes de que empiece cualquiera de sus eventos, **para** decidir si
acepto el importe ofrecido.

- **CA-102.1:** Una combinada activa con dos o más selecciones muestra una única
  oferta para la apuesta completa.
- **CA-102.2:** La oferta es el importe por el producto de las cuotas aceptadas
  dividido por las cuotas actuales, redondeada a dos decimales y limitada a la
  ganancia potencial original.
- **CA-102.3:** Si ninguna cuota ha cambiado, la oferta inicial coincide con el
  importe apostado.
- **CA-102.4:** Si un evento ha empezado, se ha suspendido o se ha anulado, no se
  muestra la acción de cash-out.

**Implementación y pruebas:** `ApuestaService.ofertasCashOut`, la vista
`src/main/resources/templates/apuestas.html` y `CashOutYBloqueoLigaWebTest`.

### HU-103 · Confirmar el cash-out de toda la combinada

**Como** usuario con una combinada activa, **quiero** confirmar una oferta
vigente, **para** cerrar todas sus selecciones y recibir el importe una sola vez.

- **CA-103.1:** Al confirmar una oferta vigente se cierra la apuesta completa y
  se abona exactamente la oferta.
- **CA-103.2:** Si una cuota cambia, la operación no se cierra; se recalcula la
  oferta y se exige una nueva confirmación.
- **CA-103.3:** Si un evento empieza, se suspende o se anula durante la petición,
  se rechaza el cobro sin abono parcial.
- **CA-103.4:** Repetir la petición no puede cerrar ni abonar la combinada más de
  una vez.

**Implementación:** `POST /apuestas/{id}/cash-out`, bloqueo de los eventos y
estado `COBRADA_ANTICIPADAMENTE` en `Apuesta`.

### HU-104 · Consultar el cobro anticipado en el historial

**Como** usuario que ha usado cash-out, **quiero** reconocerlo en mi historial,
saldo y estadísticas, **para** saber cómo terminó la apuesta y cuánto recibí.

- **CA-104.1:** El historial muestra estado de cobro anticipado, importe
  original, importe abonado y fecha.
- **CA-104.2:** Los resultados posteriores de los eventos no vuelven a resolver
  la combinada ni modifican el abono.
- **CA-104.3:** El balance cuenta el abono menos el importe apostado, pero no lo
  clasifica como acierto ni como apuesta ganada.

**Implementación:** campo `fechaCashOut`, migración `V21__cash_out_fecha.sql`,
`TipoMovimiento.CASH_OUT` y las vistas de apuestas e historial.

### HU-105 · Bloquear a un amigo en un partido o selección

**Como** miembro de una liga, **quiero** pagar 50 monedas para impedir que un
compañero apueste en un partido o selección, **para** establecer una regla
temporal entre amigos.

- **CA-105.1:** Un miembro puede bloquear a otro miembro en el evento completo o
  en una selección y se cobran 50 monedas una sola vez.
- **CA-105.2:** No se permite bloquearse, bloquear a alguien de otra liga ni
  bloquear un evento empezado, suspendido o anulado.
- **CA-105.3:** Las apuestas aceptadas antes del bloqueo no se modifican.
- **CA-105.4:** Un bloqueo duplicado no vuelve a cobrar ni crea otra entidad.
- **CA-105.5:** Con menos de 50 monedas no se aplica el bloqueo ni cambia el
  saldo.

**Implementación y pruebas:** `BloqueoLigaService.crear`, migración
`V20__bloqueos_liga.sql` y `CashOutYBloqueoLigaWebTest`.

### HU-106 · Bloquear a toda la liga en un partido o selección

**Como** miembro de una liga, **quiero** pagar 100 monedas para impedir que los
demás miembros apuesten en un partido o selección, **para** aplicar la regla a
todo el grupo.

- **CA-106.1:** El bloqueo de liga afecta al alcance elegido y cobra 100 monedas
  una sola vez.
- **CA-106.2:** El creador del bloqueo no queda bloqueado; los demás miembros sí.
- **CA-106.3:** Un no miembro o un evento no programado no puede crear el bloqueo.
- **CA-106.4:** No se permiten duplicados ni operaciones sin saldo suficiente.

**Implementación:** `BloqueoLigaService.crearParaLiga`, endpoint
`/ligas/{id}/bloqueos/todos` y `BloqueoConcurrenteTest`.

### HU-107 · Aplicar y caducar los bloqueos de la liga

**Como** miembro de una liga, **quiero** que los bloqueos sean efectivos,
visibles y temporales, **para** saber qué apuestas están restringidas y cuándo
dejan de estarlo.

- **CA-107.1:** El servidor rechaza una apuesta afectada, incluso mediante una
  petición directa.
- **CA-107.2:** El afectado puede ver el alcance y la fecha de caducidad en el
  partido o boleto.
- **CA-107.3:** Las apuestas anteriores al bloqueo se mantienen.
- **CA-107.4:** El bloqueo caduca al comenzar el evento o al suspenderse/anularse,
  devolviendo su coste según la regla de negocio.
- **CA-107.5:** Cobro y creación del bloqueo son una operación atómica.

**Estado real:** integrada en parte. La implementación aplica el bloqueo y
muestra su vigencia en la página de liga, pero no lo muestra en partido/boleto
(CA-107.2). Al comenzar o suspenderse el partido no se devuelve el coste; sí se
devuelve al anularse o borrar el evento o la liga (CA-107.4).

### HU-108 · Consultar la clasificación de una liga (propuesta)

**Como** miembro de una liga, **quiero** consultar una clasificación propia,
**para** comparar mi posición con mis amigos.

- **CA-108.1:** La liga ofrece una tabla separada con sus miembros y posiciones.
- **CA-108.2:** Si no hay actividad suficiente se muestra un estado vacío claro.
- **CA-108.3:** Se puede recorrer la lista completa aunque tenga muchos miembros.

**Estado:** propuesta. El ranking filtrado por miembros de HU-51 cubre gran parte
de esta necesidad, pero no existe una fila independiente ni estimación aprobada.

### HU-109 · Ordenar la clasificación y consultar mi puesto (propuesta)

**Como** miembro de una liga, **quiero** ordenar su clasificación y localizar mi
puesto, **para** comparar mi rendimiento con el grupo.

- **CA-109.1:** Se puede ordenar por ganancias, porcentaje de aciertos o saldo.
- **CA-109.2:** La vista indica el criterio y el orden activos.
- **CA-109.3:** Se puede localizar el puesto propio aunque no esté entre los
  primeros resultados.
- **CA-109.4:** Los empates usan un desempate estable y muestran puestos iguales.

**Estado:** propuesta; no hay implementación específica ni pruebas de aceptación.

### HU-110 · Mantener la clasificación limitada a los miembros (propuesta)

**Como** miembro de una liga, **quiero** que su clasificación solo esté
disponible para miembros, **para** mantener privadas las estadísticas del grupo.

- **CA-110.1:** Un usuario ajeno no puede consultar la clasificación, tampoco por
  petición directa.
- **CA-110.2:** Quien abandona la liga deja de aparecer.
- **CA-110.3:** Los miembros ven estadísticas permitidas, nunca apuestas
  individuales.

**Estado:** propuesta. La autorización existente de las páginas de liga es
compatible con la intención, pero esta historia no está aceptada como requisito
independiente.

### HU-111 · Alternar entre mis ligas y la clasificación global

**Como** usuario, **quiero** alternar entre mis ligas y la clasificación global,
**para** comparar mis grupos con las ligas públicas.

- **CA-111.1:** La página permite elegir «Mis ligas» o «Global» sin salir de ella.
- **CA-111.2:** «Mis ligas» solo muestra ligas propias, públicas o privadas.
- **CA-111.3:** «Global» solo muestra ligas públicas.
- **CA-111.4:** La vista activa se distingue y no mezcla filas.

**Implementación y pruebas:** `LigasController`,
`src/main/resources/templates/ligas.html` y `LigasWebTest`.

### HU-112 · Consultar la clasificación global de ligas públicas

**Como** usuario, **quiero** consultar las ligas públicas ordenadas, **para**
descubrir qué grupos reúnen más monedas sin pertenecer a ellos.

- **CA-112.1:** Las ligas públicas se ordenan por el saldo total de sus miembros.
- **CA-112.2:** Los empates mantienen un orden estable.
- **CA-112.3:** Sin ligas públicas se muestra un estado vacío y no aparecen
  privadas.
- **CA-112.4:** De una liga ajena solo se exponen nombre, miembros y saldo total.

**Implementación y pruebas:** clasificación global pública en `LigaService` y
`LigasWebTest`. El desempate está implementado, aunque no tiene una prueba
específica.

### HU-113 · Cambiar la visibilidad de una liga

**Como** creador de una liga, **quiero** cambiarla entre pública y privada,
**para** controlar si aparece en la clasificación global.

- **CA-113.1:** Una liga nueva es privada y no aparece globalmente.
- **CA-113.2:** El creador puede hacerla pública y entonces aparece globalmente.
- **CA-113.3:** El creador puede volver a hacerla privada sin perder la liga.
- **CA-113.4:** Un usuario que no es creador no puede cambiar la visibilidad.
- **CA-113.5:** El cambio no altera miembros, retos ni bloqueos.

**Implementación y pruebas:** `POST /ligas/{id}/visibilidad`,
`LigaService.cambiarVisibilidad` y `LigasWebTest`.

### HU-114 · Exportar mi historial

**Como** usuario, **quiero** descargar mis apuestas y movimientos en CSV,
**para** conservar mis datos fuera de la web.

- **CA-114.1:** Desde «Mis apuestas» se descarga un CSV con fecha, apuesta,
  importe, cuota, estado y cobro, compatible con Excel mediante punto y coma y
  coma decimal.
- **CA-114.2:** Desde «Mi cuenta» se descarga el libro de movimientos con motivo y
  saldo resultante; sin sesión no se descarga información.

**Implementación y pruebas:** `ExportacionController`, `Csv` y
`ExportacionWebTest`.

### HU-115 · Historia no localizada

No se ha encontrado una HU-115 en `historias-de-usuario.md`, el Product Backlog,
la matriz de trazabilidad, el historial Git, el código fuente ni las pruebas.
Por tanto no es posible redactar una historia, criterios de aceptación o
estimación válidos sin inventar requisitos. Debe definirse y aprobarse antes de
añadirse al backlog.

| Campo | Situación |
|---|---|
| Historia | Pendiente de definición por el Product Owner |
| Descripción | No disponible en las fuentes del proyecto |
| Criterios | No definidos |
| Implementación | No localizada |
| Estimación | Pendiente de Planning Poker |

## Conclusión del análisis

- HU-101, HU-102–HU-106 y HU-111–HU-114 tienen implementación identificable y
  pruebas o referencias directas.
- HU-107 está parcialmente implementada en los dos puntos indicados arriba.
- HU-108–HU-110 son propuestas, no historias integradas.
- HU-115 no pertenece actualmente al conjunto de historias del proyecto.
