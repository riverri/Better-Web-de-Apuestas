# Historias de usuario

El documento completo, con la ficha y los criterios de aceptación de cada historia, está en [`docs/requisitos/historias-de-usuario.md`](https://github.com/riverri/IS1/blob/main/docs/requisitos/historias-de-usuario.md).

## Formato
- **Historia:** *Como [actor], quiero [acción], para [objetivo]*.
- **Criterios de aceptación:** cada uno con un identificador **CA-xx.y** (historia xx, criterio y) y en tres partes: **Dado** (situación de partida), **Cuando** (la acción) y **Entonces** (el resultado esperado).

Ejemplo:

| ID | Dado | Cuando | Entonces |
|---|---|---|---|
| CA-05.1 | Un evento programado | Lo suspendo | Deja de admitir apuestas nuevas hasta que lo reactive |
| CA-05.2 | Un evento con apuestas | Lo anulo | Se devuelve a cada usuario el importe que apostó en él |

La [matriz de trazabilidad](https://github.com/riverri/IS1/blob/main/docs/requisitos/trazabilidad.md) usa los mismos identificadores para enlazar cada criterio con su prueba. Cómo cumple cada historia el criterio INVEST está en [invest.md](https://github.com/riverri/IS1/blob/main/docs/requisitos/invest.md).

## Estado

| Estado | Historias |
|---|---|
| **Hechas (46)** | HU-01 a HU-14, HU-17 a HU-37, HU-44 a HU-54 |
| **Integradas (54)** | Del Sprint 3, hechas en una rama y en `main` el 21/11: HU-55 (movimientos del saldo), HU-56 a HU-59 (casino) y HU-60 a HU-62 (anuncios internos). Del Sprint 4: HU-63 a HU-68 (mercados de predicción) y HU-69 a HU-73 (cartera de criptomonedas) el 06/11; HU-76 (riesgo de la casa), HU-77 (correo al ganar), HU-78 a HU-80 (quiniela) y HU-84 (ranking por tipo de juego) el 16/11; y, hechas en ramas y en `main` el 21/11, HU-74 (baccarat), HU-75 (cash-out) y HU-81 a HU-83 (liga fantasy). Del Sprint 5: el 17/11, HU-86 a HU-92 y HU-94 a HU-96 (favoritos, supercuota, logros, retos, alertas y evolución de la cuota, resumen semanal, modo oscuro, beneficio diario y estadísticas por competición) y HU-114 (exportar el historial); el 19/11, HU-97 a HU-101 (accesibilidad); el 20/11, HU-105 a HU-107 (bloqueos de liga; HU-107 con dos criterios sin hacer) y HU-111 a HU-113 (ranking de ligas públicas); el 22/11, HU-115 y HU-116 (navegadores recordados y cambio de correo, escritas como historias el 27/11). Están en `main`; falta que el Product Owner las acepte en la review de su sprint |
| **Descartadas (16)** | HU-15 y HU-16 (cuenta bancaria y retiradas: chocan con "sin dinero real") y HU-38 a HU-43 (seguir usuarios, feed, privacidad, copiar apuestas). En su lugar se hicieron el perfil público (HU-48) y las ligas (HU-51). HU-85 y HU-93 se descartaron el 27/11 porque no eran historias de usuario; se deja su hueco para no cambiar la numeración. Lo que pedía HU-85 (tiempo de carga, ya hecho) es ahora el requisito no funcional [RNF-01](https://github.com/riverri/IS1/blob/main/docs/requisitos/requisitos-no-funcionales.md). HU-102 a HU-104 y HU-108 a HU-110 se descartaron el 07/12 porque repetían HU-75 (cash-out) y HU-51 (ranking de cada liga), como señaló la RTF del grupo GoodReads; también se deja su hueco |

En total hay **108 historias (116 números) y 272 criterios de aceptación**: 100 son de historias hechas, 159 de las integradas y 13 de las descartadas.

## Estimación

Cada historia tiene su **tamaño** (puntos de historia y líneas de código), las **horas sin IA y con IA** y el **coste de la IA**. El método completo y la ficha de cada historia están en el [documento de historias](https://github.com/riverri/IS1/blob/main/docs/requisitos/historias-de-usuario.md#estimación).

| | Puntos | Líneas | Horas sin IA | Horas con IA | Coste de la IA |
|---|---:|---:|---:|---:|---:|
| Historias hechas (46) | 189 | 15.323 | 1.102 | 180 | 180 $ |
| Historias integradas (54) | 197 | 16.154 | 1.164 | 190 | 190 $ |
| Historias descartadas (16; las 8 Won't sin líneas, horas ni coste, y los 8 huecos sin estimar) | 29 | — | — | — | — |

- **Tamaño:** las líneas de la tabla son puntos × 82, estimadas. La relación se midió al principio: 15.103 líneas de código real para 185 puntos. Hoy el Java de la aplicación ya tiene 26.938 líneas.
- **Cifras:** calculadas con `python3 scripts/totales.py` en [totales.md](https://github.com/riverri/IS1/blob/main/docs/requisitos/totales.md).
- **Sin IA:** unas 14 líneas terminadas por hora. Sale de valores de referencia en tres puntos (25, 15 y 8 líneas/h).
- **Con IA:** se suman cuatro partes.
  - **Dirigir a la IA:** medido.
  - **Revisar el código:** unas 138 líneas/h.
  - **Comprobar cada criterio:** 10 minutos por criterio.
  - **Corregir fallos:** 2,5 fallos por cada mil líneas, medido en la revisión de los 34 fallos.
  
  Revisar es lo que más tiempo lleva.
- **Coste de la IA:** medido con los tokens de la sesión de trabajo y las tarifas de la API. Son unos 11,8 $ por cada mil líneas, casi todo por volver a leer el contexto.

## Por tema

| Tema | Historias |
|---|---|
| Creador de apuestas | HU-01 a HU-07, HU-46, HU-53 |
| General | HU-08 a HU-10 |
| Gestión de usuarios | HU-11 a HU-18, HU-47 |
| Catálogo de eventos | HU-19 a HU-22 |
| Apuesta simple | HU-23 a HU-27, HU-52 |
| Apuestas combinadas | HU-28 a HU-30 |
| Banco de estadísticas | HU-31 a HU-33, HU-49, HU-50 |
| Historial y estadísticas | HU-34, HU-35 |
| Social y notificaciones | HU-36 a HU-43, HU-48, HU-51 |
| Apuestas a largo plazo | HU-44, HU-45 |
