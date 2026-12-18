# Diseño: diagramas UML

Diagramas del sistema tal como está implementado (actualizados en diciembre de 2026, con toda la ampliación que hay en `main`: casino, anuncios, movimientos, predicciones, criptomonedas, cash-out, quiniela, liga fantasy, retos, bloqueos de liga, seguimiento y cambio de correo). Están escritos en [Mermaid](https://mermaid.js.org/), que GitHub dibuja directamente al abrir este archivo. Para editarlos se puede usar el editor de <https://mermaid.live>.

1. [Casos de uso](#1-casos-de-uso)
2. [Arquitectura por capas](#2-arquitectura-por-capas)
3. [Modelo del dominio (clases)](#3-modelo-del-dominio-clases) y [juegos entre jugadores y seguimiento](#juegos-entre-jugadores-y-seguimiento)
4. [Estados de un evento, una apuesta, un mercado, un reto y una quiniela](#4-estados)
5. [Secuencia: apostar una combinada](#5-secuencia-apostar-una-combinada)
6. [Secuencia: resolver un partido](#6-secuencia-resolver-un-partido)
7. [Modelo de datos](#7-modelo-de-datos)
8. [Despliegue y recorrido de una petición](#8-despliegue-y-recorrido-de-una-petición)

## 1. Casos de uso

Mermaid no tiene diagrama de casos de uso; se representa con actores a los lados y los casos de uso en el centro. Entre paréntesis, la historia de usuario.

```mermaid
flowchart LR
    visitante(["👤 Visitante"])
    usuario(["👤 Usuario"])
    creador(["👤 Creador de apuestas"])
    api(["🌐 API football-data.org"])
    coingecko(["🌐 API CoinGecko"])

    subgraph sistema [Web de apuestas]
        direction TB
        cu1(["Consultar catálogo y cuotas (HU-08, HU-19, HU-20, HU-22)"])
        cu2(["Consultar ficha, evolución, plantilla y cara a cara (HU-31, HU-32, HU-33, HU-49)"])
        cu3(["Ver ranking y perfil de jugadores (HU-36, HU-48)"])
        cu4(["Registrarse, iniciar sesión y recuperar la contraseña (HU-11, HU-12, HU-17)"])
        cu5(["Apostar simple o combinada: 1X2, doble oportunidad, goles y ambos marcan (HU-23, HU-28, HU-29, HU-52)"])
        cu6(["Apostar a largo plazo (HU-44)"])
        cu7(["Cancelar o cambiar el importe (HU-26, HU-27)"])
        cu8(["Ver mis apuestas, historial y estadísticas (HU-24, HU-34, HU-35)"])
        cu9(["Recibir avisos (HU-37)"])
        cu10(["Gestionar mi cuenta y saldo (HU-13, HU-14, HU-47)"])
        cu17(["Juego responsable: límites y pausa (HU-10)"])
        cu18(["Eliminar mi cuenta (HU-18)"])
        cu19(["Crear ligas privadas y unirse con un código (HU-51)"])
        cu11(["Dar de alta competiciones, equipos y eventos (HU-01, HU-46)"])
        cu12(["Ajustar calificación, forma y jugadores (HU-01, HU-02, HU-50)"])
        cu13(["Introducir resultado o marcador, suspender o anular (HU-04, HU-05, HU-06, HU-52)"])
        cu14(["Gestionar mercados a largo plazo (HU-45)"])
        cu15(["Fijar límites de apuesta y activar el juego responsable (HU-07, HU-10)"])
        cu20(["Ver las cuentas de la casa (HU-53)"])
        cu16(["Sincronizar partidos, resultados y plantillas (HU-21, HU-25, HU-50)"])
        cu21(["Resolver y pagar las apuestas (HU-25, HU-30)"])
        cu22(["Calcular las cuotas (HU-03, HU-20)"])
        cu23(["Ver anuncios de otras secciones (HU-60, HU-62)"])
        cu24(["Jugar al casino: ruleta, blackjack y baccarat (HU-56, HU-57, HU-58, HU-74)"])
        cu25(["Comprar y vender en mercados de predicción (HU-64 a HU-68)"])
        cu26(["Comprar y vender criptomonedas y ver mi cartera (HU-69 a HU-72)"])
        cu27(["Cobrar una apuesta antes de tiempo (HU-75)"])
        cu28(["Echar un boleto de la quiniela (HU-79)"])
        cu29(["Equipo fantasy: fichar y ver la clasificación (HU-81, HU-82, HU-83)"])
        cu30(["Retar a otro jugador 1 contra 1 (HU-89)"])
        cu31(["Bloquear a un amigo o a la liga en un partido (HU-105 a HU-107)"])
        cu32(["Clasificación de mis ligas y de las ligas públicas (HU-111 a HU-113)"])
        cu33(["Seguir equipos favoritos, alertas y evolución de la cuota (HU-86, HU-90, HU-91)"])
        cu34(["Logros, ranking por juego y estadísticas por competición (HU-84, HU-88, HU-96)"])
        cu35(["Correos: premio y resumen semanal (HU-77, HU-92)"])
        cu36(["Exportar mi historial en CSV (HU-114)"])
        cu37(["Ver mis movimientos del saldo (HU-55)"])
        cu38(["Cambiar mi correo y recordar el navegador (HU-115, HU-116)"])
        cu39(["Configurar el casino y las criptomonedas (HU-59, HU-73)"])
        cu40(["Gestionar anuncios (HU-61)"])
        cu41(["Crear, cerrar, anular y resolver mercados de predicción (HU-63, HU-66)"])
        cu42(["Montar y repartir quinielas (HU-78, HU-80)"])
        cu43(["Riesgo por evento, supercuotas y beneficio diario (HU-76, HU-87, HU-95)"])
        cu44(["Actualizar los precios de las criptomonedas (HU-69)"])
    end

    usuario -- «hereda» --> visitante
    creador -- «hereda» --> visitante

    visitante --- cu1 & cu2 & cu3 & cu4 & cu23
    usuario --- cu5 & cu6 & cu7 & cu8 & cu9 & cu10 & cu17 & cu18 & cu19
    usuario --- cu24 & cu25 & cu26 & cu27 & cu28 & cu29 & cu30
    usuario --- cu31 & cu32 & cu33 & cu34 & cu35 & cu36 & cu37 & cu38
    creador --- cu11 & cu12 & cu13 & cu14 & cu15 & cu20
    creador --- cu39 & cu40 & cu41 & cu42 & cu43
    api --- cu16
    coingecko --- cu44

    cu1 -. «include» .-> cu22
    cu5 -. «include» .-> cu22
    cu13 -. «include» .-> cu21
    cu16 -. «include» .-> cu21
    cu9 -. «extend» .-> cu21
    cu7 -. «extend» .-> cu8
    cu27 -. «extend» .-> cu8
    cu35 -. «extend» .-> cu21
    cu26 -. «include» .-> cu44
```

- **«hereda»** es una generalización: el usuario y el creador pueden hacer todo lo del visitante. El creador hereda del visitante y no del usuario porque no puede apostar ni entrar en ligas.
- **«include»**: el caso de uso siempre usa el otro (apostar siempre calcula las cuotas; introducir un resultado siempre resuelve las apuestas).
- **«extend»**: el caso de uso amplía el otro solo a veces (el aviso y el correo de premio solo salen si la apuesta cambia de estado; cancelar, cambiar el importe o cobrar antes de tiempo se hace desde *Mis apuestas*).
- Comprar o vender criptomonedas siempre usa un precio reciente de CoinGecko; si el guardado ha caducado, se pide uno nuevo.

## 2. Arquitectura por capas

Aplicación web monolítica con Spring Boot (MVC). Cada paquete agrupa una parte del dominio con sus controladores, servicios, entidades y repositorios.

```mermaid
flowchart TB
    navegador["Navegador (HTML generado con Thymeleaf + CSS)"]

    subgraph presentacion [Presentación]
        controladores["Controladores Spring MVC<br/>EventosController · ApuestaController · BoletoController<br/>MercadosController · LigasController · RetosController · GestionController<br/>CasinoController · QuinielaController · FantasyController · SeguimientoController…"]
        plantillas["Plantillas Thymeleaf<br/>templates/*.html"]
    end

    subgraph negocio [Lógica de negocio]
        servicios["Servicios<br/>ApuestaService · BoletoService · ResolucionService · CalculadoraCuotas<br/>RankingService · LigaService · RetoService · CuentasCasaService · RiesgoService<br/>CasinoService · QuinielaService · FantasyService · AlertasService…"]
        dominio["Entidades del dominio<br/>Apuesta · Seleccion · Evento · Equipo · Mercado · Liga · Reto · Quiniela · Partida · Usuario…"]
    end

    subgraph datos [Acceso a datos]
        repositorios["Repositorios Spring Data JPA"]
        flyway["Migraciones Flyway<br/>V1 … V40"]
        h2[("Base de datos<br/>H2 en local (./datos/apuestas)<br/>PostgreSQL en el servidor")]
    end

    seguridad["Spring Security<br/>login, roles USUARIO / CREADOR"]
    api["API football-data.org"]
    coingecko["API CoinGecko"]
    programada["Tareas programadas<br/>sincronización cada 30 min, plantillas cada día,<br/>precios, alertas, resumen semanal, manos de blackjack<br/>abandonadas, registros caducados, keep-alive"]
    cache["Cachés de consultas<br/>ranking, fantasy… (se vacían al cambiar las entidades)"]

    navegador -->|HTTP| seguridad --> controladores
    controladores --> plantillas
    controladores --> servicios
    servicios --> dominio
    servicios --> repositorios --> h2
    flyway --> h2
    programada --> servicios
    servicios -->|RestClient| api
    servicios -->|RestClient| coingecko
    servicios --> cache
```

| Paquete | Contenido |
|---|---|
| `usuarios` | Registro con correo confirmado, inicio de sesión, recordar el navegador, cuenta, cambio de correo, saldo, recargas y movimientos del saldo |
| `equipos` | Competiciones, equipos, deportes y forma |
| `eventos` | Eventos, catálogo, ficha de equipo y cara a cara |
| `cuotas` | Algoritmo de cuotas (calidad, forma y volumen), otros tipos de apuesta e historial de cuotas |
| `apuesta` | Apuestas, selecciones, boleto, resolución, cash-out, supercuotas, límites, juego responsable, ranking, logros, riesgo y cuentas de la casa, correos, exportación y registro de tareas programadas |
| `ligas` | Ligas privadas y públicas, clasificación, retos 1 contra 1 y bloqueos |
| `casino` | Ruleta, blackjack y baccarat, con su configuración |
| `anuncios` | Anuncios de otras secciones y sus clics |
| `prediccion` | Mercados de predicción de sí o no (LMSR) |
| `cripto` | Criptomonedas a precio real, compra, venta y cartera |
| `quiniela` | Quinielas, sus partidos y los boletos |
| `fantasy` | Equipos fantasy, fichajes y puntos |
| `seguimiento` | Equipos favoritos y alertas de cuota |
| `cache` | Cachés de consultas costosas y su invalidación |
| `mercados` | Mercados a largo plazo y sus candidatos |
| `notificaciones` | Avisos a los usuarios |
| `gestion` | Panel del creador de apuestas |
| `api` | Cliente de football-data.org y sincronización |
| `config`, `web` | Seguridad, datos iniciales, reloj y utilidades de las vistas |

## 3. Modelo del dominio (clases)

Atributos y operaciones principales; se omiten los getters y los constructores.

```mermaid
classDiagram
    direction LR

    class Usuario {
        -long version
        -String email
        -boolean emailVerificado
        -String nombre
        -String passwordHash
        -Rol rol
        -BigDecimal saldo
        -LocalDateTime ultimaRecarga
        -BigDecimal limiteDiario
        -BigDecimal limiteSemanal
        -LocalDateTime pausaHasta
        -boolean eliminado
        -boolean correosActivados
        -boolean resumenSemanal
        +cargar(importe, tipo, concepto, ahora)
        +abonar(importe, tipo, concepto, ahora)
        +ajustar(diferencia, tipo, concepto, ahora)
        -mover(importe, tipo, concepto, fecha)
        +aplicarRecargaPeriodica(ahora, periodo, importe) bool
        +cambiarNombre(nombre)
        +fijarLimites(diario, semanal)
        +pausarHasta(fecha)
        +enPausa(ahora) bool
        +eliminar(hash, ahora)
    }

    class MovimientoSaldo {
        -TipoMovimiento tipo
        -BigDecimal importe
        -BigDecimal saldoResultante
        -String concepto
        -LocalDateTime fecha
    }

    class Anuncio {
        -String titulo
        -String texto
        -String icono
        -String destino
        -Set~Ubicacion~ ubicaciones
        -int prioridad
        -boolean activo
        -LocalDateTime desde
        -LocalDateTime hasta
        -long impresiones
        +seMuestra(donde, conSesion, ahora) bool
        +cambiar(...)
        +activar(activo)
    }

    class ClicAnuncio {
        -String origen
        -LocalDateTime fecha
    }

    class Partida {
        -long version
        -TipoJuego juego
        -BigDecimal apostado
        -BigDecimal premio
        -EstadoPartida estado
        -String apuesta
        -String resultado
        -String estadoJuego
        -LocalDateTime fecha
        +getBalance() BigDecimal
    }

    class ConfiguracionCasino {
        -boolean activo
        -BigDecimal importeMinimo
        -BigDecimal importeMaximo
        -int barajas
        -boolean bancaPideCon17Blando
        -PagoBlackjack pagoBlackjack
        +cambiar(...)
        +getVentajaRuleta() BigDecimal
        +getVentajaBlackjack() BigDecimal
    }

    class ManoBaccarat {
        +jugar(azar)$ ManoBaccarat
        +ganador() ApuestaBaccarat
    }

    class ManoBlackjack {
        +repartir(barajas, azar)$ ManoBlackjack
        +pedir(pideCon17Blando)
        +plantarse(pideCon17Blando)
        +doblar(pideCon17Blando)
        +resultado() ResultadoMano
        +valor(cartas)$ int
    }

    class MercadoPrediccion {
        -long version
        -String pregunta
        -String descripcion
        -LocalDateTime cierre
        -EstadoPrediccion estado
        -Lado resultado
        -BigDecimal liquidez
        -BigDecimal comision
        -BigDecimal qSi
        -BigDecimal qNo
        -LocalDateTime creado
        +admiteOperaciones(ahora) bool
        +precio(lado) double
        +getPerdidaMaxima() BigDecimal
    }

    class PosicionPrediccion {
        -Lado lado
        -BigDecimal participaciones
        -BigDecimal invertido
        -BigDecimal pagado
        +getValorActual() BigDecimal
    }

    class OperacionPrediccion {
        -Lado lado
        -Tipo tipo
        -BigDecimal participaciones
        -BigDecimal importe
        -BigDecimal comision
        -BigDecimal precioSiDespues
        -LocalDateTime fecha
    }

    class Lmsr {
        <<utilidad>>
        +coste(qSi, qNo, b)$ double
        +precioSi(qSi, qNo, b)$ double
        +participacionesPorDinero(si, dinero, qSi, qNo, b)$ double
        +dineroPorVenta(si, participaciones, qSi, qNo, b)$ double
    }

    class Criptomoneda {
        -String simbolo
        -String nombre
        -String idApi
        -CategoriaCripto categoria
        -boolean activa
        -int orden
        -BigDecimal precio
        -BigDecimal variacion24h
        -LocalDateTime actualizado
        +precioAlDia(ahora, minutos) bool
    }

    class PosicionCripto {
        -BigDecimal cantidad
        -BigDecimal coste
        +getValor() BigDecimal
        +getGanancia() BigDecimal
    }

    class OperacionCripto {
        -Tipo tipo
        -BigDecimal cantidad
        -BigDecimal precio
        -BigDecimal importe
        -BigDecimal comision
        -LocalDateTime fecha
    }

    class PrecioCripto {
        -BigDecimal precio
        -LocalDateTime fecha
    }

    class ConfiguracionCripto {
        -boolean activo
        -BigDecimal comision
        -int minutosValidez
    }

    class FuentePrecios {
        <<interface>>
        +precios(ids) Map
    }

    class CoinGeckoCliente

    class CasinoService {
        <<service>>
        +girarRuleta(email, tipo, numero, importe) Partida
        +jugarBaccarat(email, apuesta, importe) JugadaBaccarat
        +empezarBlackjack(email, importe) Partida
        +pedir(email, id) Partida
        +plantarse(email, id) Partida
        +doblar(email, id) Partida
    }

    class Competicion {
        -String nombre
        -Deporte deporte
    }

    class Equipo {
        -String nombre
        -Deporte deporte
        -Double calidad
        -Forma forma
        -String escudoUrl
        -Integer idExterno
        +participaEn(competicionId) bool
    }

    class Jugador {
        -String nombre
        -Posicion posicion
        -Integer dorsal
        -String nacionalidad
        -LocalDate fechaNacimiento
        -double nota
        -Integer idExterno
        +cambiarNota(nota)
        +actualizar(equipo, nombre, posicion, dorsal, nacionalidad, fecha)
    }

    class Alineacion {
        <<record>>
        String sistema
        List~Linea~ lineas
        double notaMedia
        +de(plantilla)$ Alineacion
    }

    class Evento {
        -LocalDateTime fechaHora
        -EstadoEvento estado
        -Resultado resultado
        -Integer golesLocal
        -Integer golesVisitante
        -String fase
        -Long idExterno
        -boolean suspendidoPorApi
        -boolean resultadoManual
        -boolean fechaManual
        +admiteApuestas(ahora) bool
        +finalizar(resultado)
        +finalizarConMarcador(local, visitante)
        +suspender()
        +suspenderPorApi()
        +reactivar(ahora)
        +anular()
        +modificar(local, visitante, fecha, fase, ahora)
    }

    class Apuesta {
        -long version
        -BigDecimal importe
        -BigDecimal importeInicial
        -BigDecimal cuota
        -EstadoApuesta estado
        -BigDecimal pagado
        -LocalDateTime fecha
        -LocalDateTime fechaCobroAnticipado
        +anadir(evento, pronostico, cuota)
        +anadir(evento, especial, cuota)
        +anadir(candidato, cuota)
        +resolver(evento, resultado, ahora)
        +resolver(mercado, ganador, ahora)
        +anular(evento, ahora)
        +anular(mercado, ahora)
        +cancelar(ahora)
        +cobrarAnticipado(importe, ahora)
        +cambiarImporte(nuevo, cuotas, ahora)
        +getGananciaPotencial() BigDecimal
    }

    class Seleccion {
        -long version
        -Resultado pronostico
        -Especial especial
        -BigDecimal cuota
        -EstadoSeleccion estado
        +getCuotaEfectiva() BigDecimal
        +isLargoPlazo() bool
    }

    class Mercado {
        -String nombre
        -Deporte deporte
        -LocalDateTime cierre
        -EstadoMercado estado
        +anadirCandidato(nombre, cuota) Candidato
        +admiteApuestas(ahora) bool
        +cerrar()
        +resolver(ganador)
        +anular()
    }

    class Candidato {
        -String nombre
        -BigDecimal cuota
        +cambiarCuota(cuota)
    }

    class Limites {
        -BigDecimal importeMinimo
        -BigDecimal importeMaximo
        -int maxSelecciones
        -boolean juegoResponsable
        -BigDecimal alertaRiesgo
        +comprobarImporte(importe)
        +comprobarSelecciones(n)
    }

    class TareaRealizada {
        -String nombre
        -LocalDateTime ultima
        +marcar(cuando)
    }

    class TokenRecuperacion {
        -String hash
        -LocalDateTime caduca
        -boolean usado
        +valido(ahora) bool
        +usar()
    }

    class TokenVerificacionCorreo {
        -String hash
        -LocalDateTime caduca
        -boolean usado
    }

    class CambioCorreoPendiente {
        -String hash
        -String nuevoEmail
        -LocalDateTime caduca
        -boolean usado
    }

    class RegistroPendiente {
        -String email
        -String tokenHash
        -LocalDateTime caduca
    }

    class Notificacion {
        -String texto
        -String tipo
        -LocalDateTime fecha
        -boolean leida
        +marcarLeida()
    }

    class CalculadoraCuotas {
        <<service>>
        +calcular(evento) Cuotas
        +especiales(evento) Map~Especial, BigDecimal~
    }

    class Especial {
        <<enumeration>>
        DOBLE_1X
        DOBLE_X2
        DOBLE_12
        MAS_2_5
        MENOS_2_5
        AMBOS_SI
        AMBOS_NO
        +acierta(resultado, golesLocal, golesVisitante) Boolean
    }

    class Liga {
        -String nombre
        -String codigo
        -LocalDateTime creada
        -boolean publica
        +esMiembro(usuario) bool
        +esCreador(usuario) bool
    }

    class Cuotas {
        <<record>>
        BigDecimal local
        BigDecimal empate
        BigDecimal visitante
    }

    class Boleto {
        <<sesión>>
        +anadir(eventoId, resultado, cuota)
        +quitar(eventoId)
    }

    Usuario "1" --> "*" Apuesta : hace
    Usuario "1" --> "*" Notificacion : recibe
    Usuario "1" *-- "*" MovimientoSaldo : movimientos del saldo
    ClicAnuncio "*" --> "1" Anuncio : en
    ClicAnuncio "*" --> "0..1" Usuario : pulsado por
    Partida "*" --> "1" Usuario : juega
    Partida ..> ManoBlackjack : guarda en estadoJuego
    CasinoService ..> ManoBaccarat : juega de una vez
    CasinoService ..> ConfiguracionCasino : límites y reglas
    CasinoService ..> Partida : crea y paga
    PosicionPrediccion "*" --> "1" MercadoPrediccion : en
    PosicionPrediccion "*" --> "1" Usuario : de
    OperacionPrediccion "*" --> "1" MercadoPrediccion : en
    OperacionPrediccion "*" --> "1" Usuario : de
    MercadoPrediccion ..> Lmsr : precio
    PrecioCripto "*" --> "1" Criptomoneda : histórico de
    PosicionCripto "*" --> "1" Criptomoneda : de
    PosicionCripto "*" --> "1" Usuario : de
    OperacionCripto "*" --> "1" Criptomoneda : de
    OperacionCripto "*" --> "1" Usuario : de
    CoinGeckoCliente ..|> FuentePrecios
    FuentePrecios ..> Criptomoneda : precio real
    TokenRecuperacion "*" --> "1" Usuario : recupera
    TokenVerificacionCorreo "*" --> "1" Usuario : confirma el correo
    CambioCorreoPendiente "*" --> "1" Usuario : cambia el correo
    RegistroPendiente ..> Usuario : al confirmar crea
    Liga "*" --> "1" Usuario : creador
    Liga "*" --> "*" Usuario : miembros
    Seleccion "*" --> "0..1" Especial : tipo
    Apuesta "1" *-- "1..*" Seleccion : selecciones
    Seleccion "*" --> "0..1" Evento : pronóstico sobre
    Seleccion "*" --> "0..1" Candidato : o candidato
    Evento "*" --> "1" Competicion
    Evento "*" --> "1" Equipo : local
    Evento "*" --> "1" Equipo : visitante
    Equipo "*" --> "*" Competicion : participa en
    Mercado "1" *-- "2..*" Candidato : candidatos
    Mercado "*" --> "0..1" Candidato : ganador
    Candidato "*" --> "0..1" Equipo : es
    Jugador "*" --> "1" Equipo : juega en
    Alineacion ..> Jugador : elige los de mejor nota
    CalculadoraCuotas ..> Evento : usa calidad y forma
    CalculadoraCuotas ..> Cuotas : crea
    Boleto ..> Apuesta : al confirmar crea
```

**Enumerados:** `Posicion` (PORTERO, DEFENSA, CENTROCAMPISTA, DELANTERO), `Deporte` (FUTBOL, BALONCESTO, TENIS, AUTOMOVILISMO, MOTOCICLISMO), `Forma` (MUY_MALA … MUY_BUENA), `Rol` (USUARIO, CREADOR), `Resultado` (LOCAL, EMPATE, VISITANTE), `Especial` (doble oportunidad, goles y ambos marcan), `EstadoEvento`, `EstadoApuesta` (ACTIVA, GANADA, PERDIDA, ANULADA, CANCELADA, COBRADA), `EstadoSeleccion`, `EstadoMercado`, `TipoJuego` del casino (RULETA, BLACKJACK, BACCARAT), `ApuestaRuleta`, `ApuestaBaccarat` (JUGADOR, BANCA, EMPATE), `PagoBlackjack` (TRES_A_DOS, SEIS_A_CINCO), `EstadoPartida` (EN_CURSO, TERMINADA), `EstadoPrediccion`, `Lado` (SI, NO), `CategoriaCripto` (MEMECOIN, REFERENCIA), `EstadoReto`, `EstadoQuiniela`, `CriterioRanking` (SALDO, GANANCIAS, ACIERTOS), el `TipoJuego` del ranking por juego (DEPORTES, PREDICCIONES, CRIPTO, MEMECOINS, QUINIELA; está en `apuesta` y no es el del casino), `Ubicacion` (secciones donde sale un anuncio y a las que lleva) y `TipoMovimiento` (uno por cada forma de mover el saldo: bienvenida, recarga, apuesta, subida de importe, premio, devolución, corrección, cobro anticipado, casino, predicción, cripto, quiniela, reto, bloqueo de liga, baja y saldo inicial).

**Decisiones de diseño:**
- **Una apuesta simple es una combinada de una sola selección,** así hay una única forma de guardar, pagar y mostrar las apuestas.
- **Una selección apunta a un evento (con su pronóstico 1X2 o un tipo especial) o a un candidato de un mercado,** nunca a los dos. Por eso las apuestas a largo plazo y los nuevos tipos comparten historial, estadísticas y ranking con el resto.
- **Las apuestas de goles necesitan el marcador:** si solo se conoce el ganador, se anulan (cuota 1,00) en lugar de darse por falladas.
- **El ranking de una liga es el ranking general filtrado por sus miembros,** así los criterios y las cifras son siempre los mismos.
- **La cuota se guarda en cada selección al apostar:** los cambios posteriores (forma, dinero apostado, cuotas del creador) no afectan a las apuestas ya hechas.
- **`pagado` guarda lo que ya se ha abonado,** así una corrección de resultado paga o retira solo la diferencia.
- **El saldo solo cambia en `Usuario.mover`, que apunta cada cambio en el libro de movimientos (HU-55):** así ningún camino puede mover el saldo sin dejar rastro, y el último saldo resultante coincide siempre con el saldo.
- **El precio de los mercados de predicción lo pone un LMSR:** siempre hay contrapartida, los precios están entre 0 y 1 y suman 1, y la casa pierde como mucho b · ln 2 por mercado. Son cuentas en `double`; el dinero se redondea a favor de la casa (comisión hacia arriba, pagos hacia abajo). Se llama `MercadoPrediccion` para no confundirlo con el `Mercado` a largo plazo.
- **En las criptomonedas solo el precio es real:** se descarga de CoinGecko (`FuentePrecios`, que las pruebas sustituyen por una falsa) y 1 monedita = 1 €. La casa hace de contrapartida, como en el casino. Un precio solo sirve unos minutos y se comprueba que no haya cambiado al confirmar, para que nadie compre sabiendo ya que ha subido. La llamada a la API va fuera de la transacción. La cantidad se redondea hacia abajo y la comisión hacia arriba. Lo comprado cuenta en el juego responsable, pero la cartera no cuenta en el ranking (que mira el saldo).
- **El casino es un módulo de juego genérico ligero:** `Partida` guarda lo común (quién, cuánto, cómo acabó) y `CasinoService` hace el cobro, el pago, los límites y el juego responsable una sola vez; cada juego solo aporta sus reglas (`ApuestaRuleta`, `ManoBlackjack`, `ManoBaccarat` con `ApuestaBaccarat`). El azar lo decide el servidor y la mano de blackjack se guarda en la partida, nunca en el navegador.
- **Los anuncios son datos, no código:** el creador decide en Gestión qué se promociona y dónde; las plantillas solo pintan el que elige `AnunciosAdvice` en la cabecera común, y el azar (`RandomGenerator`) se inyecta como el reloj.
- **El cobro anticipado (cash-out) cierra la apuesta entera en el estado COBRADA:** se abona la oferta una sola vez y se guarda la fecha. Para calcular la oferta no cuenta el volumen del propio jugador en esos eventos, así nadie puede mover su propia oferta con otras apuestas (#134).
- **Las cuentas nuevas no existen hasta confirmar el correo:** el registro queda en `RegistroPendiente` y solo al abrir el enlace se crea el `Usuario`. Cambiar el correo sigue el mismo camino con `CambioCorreoPendiente`.
- **`Limites`, `ConfiguracionCasino` y `ConfiguracionCripto` son tablas de una sola fila** que el creador cambia en Gestión. `TareaRealizada` apunta cuándo se hizo por última vez cada tarea programada (el resumen semanal), para no repetirla ni perderla si la aplicación estaba parada.
- **Eliminar una cuenta la anonimiza en lugar de borrarla:** desaparecen el email, el nombre y los avisos, pero la fila se conserva para que las apuestas ya hechas sigan cuadrando.

### Juegos entre jugadores y seguimiento

Clases de la ampliación que relacionan a los jugadores entre sí o con los partidos. `Usuario`, `Evento`, `Equipo`, `Jugador` y `Liga` son las del diagrama anterior.

```mermaid
classDiagram
    direction LR

    class Usuario
    class Evento
    class Equipo
    class Jugador
    class Liga

    class Supercuota {
        -Resultado resultado
        -BigDecimal cuota
        -BigDecimal importeMaximo
        -LocalDateTime hasta
        -LocalDateTime creada
        +isVigente(ahora) bool
    }

    class CuotaHistorica {
        -LocalDateTime fecha
        -BigDecimal local
        -BigDecimal empate
        -BigDecimal visitante
    }

    class Reto {
        -long version
        -Resultado pronosticoRetador
        -Resultado pronosticoRetado
        -BigDecimal importe
        -EstadoReto estado
        -LocalDateTime creado
        +getBote() BigDecimal
        +esDe(usuario) bool
        +rival(usuario) Usuario
    }

    class BloqueoLiga {
        -String alcance
        -String destinatarioKey
        -LocalDateTime creada
    }

    class Quiniela {
        -long version
        -String nombre
        -BigDecimal precio
        -BigDecimal comision
        -EstadoQuiniela estado
        -LocalDateTime creada
        +admiteBoletos(ahora) bool
        +isListaParaRepartir() bool
        +bote(pagado) BigDecimal
    }

    class PartidoQuiniela {
        -int orden
        +acierta(pronostico) bool
    }

    class BoletoQuiniela {
        -String pronosticos
        -BigDecimal pagado
        -Integer aciertos
        -BigDecimal premio
        -boolean devuelto
        -LocalDateTime fecha
        +pronostico(orden) Resultado
    }

    class EquipoFantasy {
        -long version
        -String nombre
        -LocalDateTime creado
        +huecos(posicion) int
        +motivoParaNoFichar(jugador) String
    }

    class FichajeFantasy {
        -Posicion posicion
        -String nombreJugador
        -BigDecimal precio
        -LocalDateTime desde
        -LocalDateTime hasta
        +cuenta(partido) bool
    }

    class AlertaCuota {
        -Resultado resultado
        -BigDecimal cuota
        -LocalDateTime creada
        -LocalDateTime avisada
    }

    class EquipoFavorito

    Supercuota "*" --> "1" Evento : mejora la cuota de
    CuotaHistorica "*" --> "1" Evento : evolución de la cuota
    Reto "*" --> "1" Usuario : retador
    Reto "*" --> "1" Usuario : retado
    Reto "*" --> "0..1" Usuario : ganador
    Reto "*" --> "1" Evento : sobre
    BloqueoLiga "*" --> "1" Liga : en
    BloqueoLiga "*" --> "1" Usuario : creador
    BloqueoLiga "*" --> "0..1" Usuario : objetivo (nadie = toda la liga)
    BloqueoLiga "*" --> "1" Evento : en el partido
    Quiniela "1" *-- "3..15" PartidoQuiniela : partidos
    PartidoQuiniela "*" --> "1" Evento
    BoletoQuiniela "*" --> "1" Quiniela : en
    BoletoQuiniela "*" --> "1" Usuario : de
    EquipoFantasy "0..1" --> "1" Usuario : de
    EquipoFantasy "1" *-- "*" FichajeFantasy : fichajes
    FichajeFantasy "*" --> "0..1" Jugador : jugador
    FichajeFantasy "*" --> "1" Equipo : club
    AlertaCuota "*" --> "1" Usuario : de
    AlertaCuota "*" --> "1" Evento : en
    EquipoFavorito "*" --> "1" Usuario : de
    EquipoFavorito "*" --> "1" Equipo : sigue
```

- **Un fichaje fantasy guarda desde y hasta cuándo** estuvo el jugador en el equipo, así los puntos de cada jornada se cuentan solo para quien lo tenía entonces. Guarda también el nombre, la posición y el club, por si el jugador desaparece de la plantilla en la API.
- **Un reto guarda el dinero de los dos** hasta que se resuelve el partido: se lo lleva quien acierta y, si el partido se anula o nadie acierta, se devuelve a cada uno lo que puso.
- **Una quiniela reparte el bote** (lo pagado por los boletos menos la comisión) a partes iguales entre los boletos con más aciertos cuando se han jugado todos sus partidos; si nadie acierta ninguno, se devuelve el precio de todos los boletos.
- **Un bloqueo de liga sin objetivo afecta a toda la liga.** El `alcance` dice qué se bloquea: el partido entero o uno de sus resultados. Su coste se apunta en las cuentas de la casa y se devuelve si se anula o se borra el partido.
- **Una supercuota solo vale para apuestas simples al 1X2** de ese partido, hasta su fecha y con su propio importe máximo.

## 4. Estados

### Evento

```mermaid
stateDiagram-v2
    [*] --> PROGRAMADO : alta (creador o API)
    PROGRAMADO --> SUSPENDIDO : suspender / aplazado en la API
    SUSPENDIDO --> PROGRAMADO : reactivar
    PROGRAMADO --> FINALIZADO : introducir resultado
    SUSPENDIDO --> FINALIZADO : introducir resultado
    FINALIZADO --> FINALIZADO : corregir resultado
    PROGRAMADO --> ANULADO : anular (se devuelve el importe)
    SUSPENDIDO --> ANULADO : anular
    FINALIZADO --> ANULADO : anular (se borra el resultado y se recalculan las apuestas)
    PROGRAMADO --> [*] : borrar (solo sin apuestas ni retos)
    FINALIZADO --> [*]
    ANULADO --> [*]
```

### Apuesta

```mermaid
stateDiagram-v2
    [*] --> ACTIVA : apostar (se descuenta el importe)
    ACTIVA --> ACTIVA : cambiar importe / se acierta una selección de la combinada
    ACTIVA --> CANCELADA : cancelar antes de empezar (se devuelve)
    ACTIVA --> GANADA : todas las selecciones acertadas o anuladas
    ACTIVA --> PERDIDA : falla una selección
    ACTIVA --> ANULADA : se anulan todas (se devuelve)
    ACTIVA --> COBRADA : cobro anticipado (cash-out)
    GANADA --> PERDIDA : corrección de resultado
    PERDIDA --> GANADA : corrección de resultado
    GANADA --> ANULADA : se anula el evento ya resuelto
    PERDIDA --> ANULADA : se anula el evento ya resuelto
    PERDIDA --> ACTIVA : se anula o corrige la selección fallada y quedan otras pendientes
    GANADA --> [*]
    PERDIDA --> [*]
    ANULADA --> [*]
    CANCELADA --> [*]
    COBRADA --> [*]
```

Cada paso a GANADA, PERDIDA o ANULADA crea un aviso para el usuario (HU-37). CANCELADA y COBRADA son definitivas: los resultados y las correcciones posteriores ya no las tocan. El cobro anticipado solo existe para apuestas a partidos, no a largo plazo.

### Mercado a largo plazo

```mermaid
stateDiagram-v2
    [*] --> ABIERTO : el creador lo da de alta
    ABIERTO --> CERRADO : cerrar antes de la fecha
    ABIERTO --> RESUELTO : marcar ganador
    CERRADO --> RESUELTO : marcar ganador
    RESUELTO --> RESUELTO : corregir ganador
    ABIERTO --> ANULADO : anular (se devuelve el importe)
    CERRADO --> ANULADO : anular
    RESUELTO --> [*]
    ANULADO --> [*]
```

Un mercado abierto deja de admitir apuestas al llegar su fecha de cierre aunque siga en ABIERTO.

El **mercado de predicción** (`EstadoPrediccion`) tiene los mismos cuatro estados y las mismas transiciones: lo que se marca o se corrige es la respuesta (sí o no) en lugar del ganador, y al anularlo se devuelve a cada uno lo que puso menos lo que ya recuperó vendiendo.

### Reto 1 contra 1

```mermaid
stateDiagram-v2
    [*] --> PENDIENTE : retar (se cobra al retador)
    PENDIENTE --> ACEPTADO : el retado acepta (se le cobra)
    PENDIENTE --> RECHAZADO : rechazar o retirar (se devuelve al retador)
    PENDIENTE --> DEVUELTO : el partido termina sin aceptar / dejan de compartir liga
    ACEPTADO --> RESUELTO : uno acierta (se lleva el bote)
    ACEPTADO --> DEVUELTO : partido anulado o nadie acierta
    RESUELTO --> DEVUELTO : corrección de resultado
    DEVUELTO --> RESUELTO : corrección de resultado
    RESUELTO --> [*]
    DEVUELTO --> [*]
    RECHAZADO --> [*]
```

### Quiniela

```mermaid
stateDiagram-v2
    [*] --> ABIERTA : el creador la monta
    ABIERTA --> REPARTIDA : jugados todos los partidos, se reparte el bote
    ABIERTA --> ANULADA : anular (se devuelven los boletos)
    REPARTIDA --> [*]
    ANULADA --> [*]
```

Una quiniela abierta deja de admitir boletos en cuanto empieza, se suspende o se anula alguno de sus partidos, aunque siga en ABIERTA.

Una **partida del casino** (`EstadoPartida`) solo tiene dos estados: la ruleta y el baccarat se crean ya en TERMINADA; el blackjack queda EN_CURSO mientras el jugador pide carta y pasa a TERMINADA al plantarse, doblar, pasarse o, si la deja abandonada, cuando la cierra la tarea programada.

## 5. Secuencia: apostar una combinada

El usuario ya ha añadido varias cuotas del catálogo a su boleto y pulsa *Confirmar apuesta* (HU-28, HU-29).

```mermaid
sequenceDiagram
    actor U as Usuario
    participant BC as BoletoController
    participant BS as BoletoService
    participant AS as ApuestaService
    participant L as Limites
    participant CC as CalculadoraCuotas
    participant A as Apuesta
    participant US as Usuario (entidad)
    participant AR as ApuestaRepository

    U->>BC: POST /boleto/confirmar (importe)
    BC->>BS: confirmar(email, boleto, importe)
    BS->>AS: apostar(email, selecciones con la cuota vista, importe)
    AS->>L: comprobarSelecciones(n) y comprobarImporte(importe)
    loop cada selección
        AS->>AS: buscar el evento y comprobar que admite apuestas
        AS->>AS: comprobar que ningún bloqueo de liga se lo impide (HU-105)
        AS->>CC: cuota(evento, pronóstico, especial)
        CC-->>AS: cuota actual (o la supercuota vigente, en una simple al 1X2)
        AS->>A: anadir(evento, pronóstico, cuota)
    end
    alt alguna cuota distinta de la vista
        AS-->>BS: CuotasCambiadasException
        BS->>BS: actualizar las cuotas del boleto
        BS-->>BC: excepción
        BC-->>U: aviso "han cambiado las cuotas", confirmar de nuevo
    else cuotas iguales
        AS->>AS: juego responsable: sin pausa y dentro de los límites del usuario (HU-10)
        AS->>US: cargar(importe, APUESTA, concepto, ahora)
        AS->>AR: save(apuesta)
        AS-->>BS: apuesta
        BS-->>BC: apuesta
        BC->>BS: vaciar(boleto)
        BC-->>U: redirige a Mis apuestas con la ganancia potencial
    end
```

## 6. Secuencia: resolver un partido

El resultado (o el marcador, en fútbol) lo introduce el creador en *Gestión* o llega de la API en la sincronización programada (HU-04, HU-25, HU-37, HU-52).

```mermaid
sequenceDiagram
    actor C as Creador / sincronización
    participant RS as ResolucionService
    participant E as Evento
    participant SR as SeleccionRepository
    participant A as Apuesta
    participant U as Usuario (entidad)
    participant AV as AvisosApuestas
    participant NS as NotificacionService
    participant RL as RetoService / BloqueoLigaService

    C->>RS: introducirResultado(eventoId, resultado) o introducirMarcador(eventoId, local, visitante)
    RS->>E: finalizar(resultado) o finalizarConMarcador(local, visitante)
    RS->>SR: findByEvento(evento)
    SR-->>RS: selecciones del evento
    loop cada selección
        RS->>A: resolver(evento, resultado, ahora)
        A->>A: marcar la selección acertada, fallada o anulada (goles sin marcador) y recalcular el estado
        A->>U: ajustar(lo que debe cobrar − lo ya pagado)
        RS->>AV: siCambia(apuesta, estado anterior, pagado anterior)
        opt ganada, perdida o anulada
            AV->>NS: avisar(usuario, tipo, texto)
        end
    end
    RS-)RL: publica EventoResuelto(evento)
    RL->>U: pagar o devolver los retos 1 contra 1 (y los bloqueos, si el partido se anula)
    RS-->>C: número de apuestas resueltas
```

## 7. Modelo de datos

Las 45 tablas que crean las migraciones de `src/main/resources/db/migration` (V1 a V40, con una carpeta para H2 y otra para PostgreSQL que dejan el mismo esquema). Corresponden a las 41 entidades JPA, más las tablas intermedias `equipo_competiciones`, `liga_miembro` y `anuncio_ubicacion` y la tabla `persistent_logins` de Spring Security.

```mermaid
erDiagram
    USUARIO ||--o{ APUESTA : hace
    USUARIO ||--o{ NOTIFICACION : recibe
    USUARIO ||--o{ TOKEN_RECUPERACION : "recupera la contraseña"
    USUARIO ||--o{ MOVIMIENTO_SALDO : "movimientos del saldo"
    ANUNCIO ||--|{ ANUNCIO_UBICACION : "se muestra en"
    ANUNCIO ||--o{ CLIC_ANUNCIO : recibe
    USUARIO |o--o{ CLIC_ANUNCIO : pulsa
    USUARIO ||--o{ PARTIDA : juega
    MERCADO_PREDICCION ||--o{ POSICION_PREDICCION : tiene
    MERCADO_PREDICCION ||--o{ OPERACION_PREDICCION : registra
    USUARIO ||--o{ POSICION_PREDICCION : "tiene participaciones"
    USUARIO ||--o{ OPERACION_PREDICCION : "compra y vende"
    CRIPTOMONEDA ||--o{ PRECIO_CRIPTO : "histórico"
    CRIPTOMONEDA ||--o{ POSICION_CRIPTO : "en carteras"
    CRIPTOMONEDA ||--o{ OPERACION_CRIPTO : registra
    USUARIO ||--o{ POSICION_CRIPTO : tiene
    USUARIO ||--o{ OPERACION_CRIPTO : "compra y vende"
    APUESTA ||--|{ SELECCION : contiene
    EVENTO ||--o{ SELECCION : "pronóstico sobre"
    CANDIDATO ||--o{ SELECCION : "apuesta a"
    COMPETICION ||--o{ EVENTO : organiza
    EQUIPO ||--o{ EVENTO : "juega como local o visitante"
    EQUIPO }o--o{ COMPETICION : "equipo_competiciones"
    MERCADO ||--|{ CANDIDATO : tiene
    CANDIDATO |o--o{ MERCADO : "ganador"
    EQUIPO |o--o{ CANDIDATO : "es"
    EQUIPO ||--o{ JUGADOR : "plantilla"
    USUARIO ||--o{ LIGA : crea
    LIGA ||--o{ LIGA_MIEMBRO : tiene
    USUARIO ||--o{ LIGA_MIEMBRO : "es miembro"
    USUARIO ||--o{ TOKEN_VERIFICACION_CORREO : "confirma el correo"
    USUARIO ||--o{ CAMBIO_CORREO_PENDIENTE : "cambia el correo"
    EVENTO ||--o{ SUPERCUOTA : "mejora"
    EVENTO ||--o{ CUOTA_HISTORICA : "evolución"
    USUARIO ||--o{ RETO : "reta o es retado"
    EVENTO ||--o{ RETO : "sobre"
    LIGA ||--o{ BLOQUEO_LIGA : tiene
    USUARIO ||--o{ BLOQUEO_LIGA : "crea o recibe"
    EVENTO ||--o{ BLOQUEO_LIGA : "en"
    QUINIELA ||--|{ PARTIDO_QUINIELA : tiene
    EVENTO ||--o{ PARTIDO_QUINIELA : "es"
    QUINIELA ||--o{ BOLETO_QUINIELA : recibe
    USUARIO ||--o{ BOLETO_QUINIELA : echa
    USUARIO ||--o| EQUIPO_FANTASY : tiene
    EQUIPO_FANTASY ||--o{ FICHAJE_FANTASY : ficha
    JUGADOR |o--o{ FICHAJE_FANTASY : "es"
    EQUIPO ||--o{ FICHAJE_FANTASY : "club"
    USUARIO ||--o{ ALERTA_CUOTA : pone
    EVENTO ||--o{ ALERTA_CUOTA : "en"
    USUARIO ||--o{ EQUIPO_FAVORITO : sigue
    EQUIPO ||--o{ EQUIPO_FAVORITO : "es"

    USUARIO {
        bigint id PK
        bigint version "bloqueo optimista"
        varchar email UK
        boolean email_verificado
        varchar nombre
        varchar password_hash
        enum rol
        numeric saldo
        timestamp ultima_recarga
        numeric limite_diario
        numeric limite_semanal
        timestamp pausa_hasta
        boolean eliminado
        boolean correos_activados
        boolean resumen_semanal
    }
    APUESTA {
        bigint id PK
        bigint version
        bigint usuario_id FK
        numeric importe
        numeric importe_inicial
        numeric cuota
        enum estado
        numeric pagado
        timestamp fecha
        timestamp fecha_cobro_anticipado
    }
    SELECCION {
        bigint id PK
        bigint version
        bigint apuesta_id FK
        bigint evento_id FK "nulo en largo plazo"
        enum pronostico "nulo en largo plazo o especial"
        enum especial "doble oportunidad, goles…"
        bigint candidato_id FK "nulo en partidos"
        numeric cuota
        enum estado
    }
    EVENTO {
        bigint id PK
        bigint competicion_id FK
        bigint local_id FK
        bigint visitante_id FK
        timestamp fecha_hora
        enum estado
        enum resultado
        integer goles_local
        integer goles_visitante
        varchar fase
        bigint id_externo UK
        boolean suspendido_por_api
        boolean resultado_manual "la API no lo pisa"
        boolean fecha_manual
    }
    EQUIPO {
        bigint id PK
        varchar nombre
        enum deporte
        float calidad
        enum forma
        varchar escudo_url
        integer id_externo UK
    }
    JUGADOR {
        bigint id PK
        bigint equipo_id FK
        varchar nombre
        enum posicion
        integer dorsal
        varchar nacionalidad
        date fecha_nacimiento
        float nota
        integer id_externo UK
    }
    LIGA {
        bigint id PK
        varchar nombre
        varchar codigo UK
        bigint creador_id FK
        timestamp creada
        boolean publica
    }
    LIGA_MIEMBRO {
        bigint liga_id PK
        bigint usuario_id PK
    }
    COMPETICION {
        bigint id PK
        varchar nombre
        enum deporte
    }
    MERCADO {
        bigint id PK
        varchar nombre
        enum deporte
        timestamp cierre
        enum estado
        bigint ganador_id FK
    }
    CANDIDATO {
        bigint id PK
        bigint mercado_id FK
        varchar nombre
        numeric cuota
        bigint equipo_id FK
    }
    NOTIFICACION {
        bigint id PK
        bigint usuario_id FK
        varchar texto
        varchar tipo
        timestamp fecha
        boolean leida
    }
    TOKEN_RECUPERACION {
        bigint id PK
        bigint usuario_id FK
        varchar hash UK "SHA-256 del código"
        timestamp caduca
        boolean usado
    }
    MERCADO_PREDICCION {
        bigint id PK
        bigint version
        varchar pregunta
        varchar descripcion
        timestamp cierre
        varchar estado
        varchar resultado
        numeric liquidez "b del LMSR"
        numeric comision
        numeric q_si
        numeric q_no
        timestamp creado
    }
    POSICION_PREDICCION {
        bigint id PK
        bigint usuario_id FK
        bigint mercado_id FK
        varchar lado "único por usuario, mercado y lado"
        numeric participaciones
        numeric invertido
        numeric pagado
    }
    OPERACION_PREDICCION {
        bigint id PK
        bigint usuario_id FK
        bigint mercado_id FK
        varchar lado
        varchar tipo
        numeric participaciones
        numeric importe
        numeric comision
        numeric precio_si_despues
        timestamp fecha
    }
    CRIPTOMONEDA {
        bigint id PK
        varchar simbolo UK
        varchar nombre
        varchar id_api UK "id en CoinGecko"
        varchar categoria
        boolean activa
        integer orden
        numeric precio "en euros"
        numeric variacion24h
        timestamp actualizado
    }
    PRECIO_CRIPTO {
        bigint id PK
        bigint cripto_id FK
        numeric precio
        timestamp fecha
    }
    POSICION_CRIPTO {
        bigint id PK
        bigint usuario_id FK
        bigint cripto_id FK "único por usuario y cripto"
        numeric cantidad
        numeric coste
    }
    OPERACION_CRIPTO {
        bigint id PK
        bigint usuario_id FK
        bigint cripto_id FK
        varchar tipo
        numeric cantidad
        numeric precio
        numeric importe
        numeric comision
        timestamp fecha
    }
    CONFIGURACION_CRIPTO {
        bigint id PK
        boolean activo
        numeric comision
        integer minutos_validez
    }
    PARTIDA {
        bigint id PK
        bigint version
        bigint usuario_id FK
        varchar juego
        numeric apostado
        numeric premio
        varchar estado
        varchar apuesta
        varchar resultado
        varchar estado_juego "mano y baraja del blackjack"
        timestamp fecha
    }
    CONFIGURACION_CASINO {
        bigint id PK "una sola fila"
        boolean activo
        numeric importe_minimo
        numeric importe_maximo
        integer barajas
        boolean banca_pide_con17_blando
        varchar pago_blackjack
    }
    ANUNCIO {
        bigint id PK
        varchar titulo
        varchar texto
        varchar icono
        varchar destino "sección de la web"
        integer prioridad
        boolean activo
        timestamp desde
        timestamp hasta
        bigint impresiones
    }
    ANUNCIO_UBICACION {
        bigint anuncio_id FK
        varchar ubicacion
    }
    CLIC_ANUNCIO {
        bigint id PK
        bigint anuncio_id FK
        bigint usuario_id FK "null si es un visitante"
        varchar origen
        timestamp fecha
    }
    MOVIMIENTO_SALDO {
        bigint id PK
        bigint usuario_id FK
        varchar tipo
        numeric importe "con signo"
        numeric saldo_resultante
        varchar concepto
        timestamp fecha
    }
    LIMITES {
        bigint id PK
        numeric importe_minimo
        numeric importe_maximo
        integer max_selecciones
        boolean juego_responsable
        numeric alerta_riesgo
    }
    TOKEN_VERIFICACION_CORREO {
        bigint id PK
        bigint usuario_id FK
        varchar hash UK
        timestamp caduca
        boolean usado
    }
    CAMBIO_CORREO_PENDIENTE {
        bigint id PK
        bigint usuario_id FK
        varchar hash UK
        varchar nuevo_email
        timestamp caduca
        boolean usado
    }
    REGISTRO_PENDIENTE {
        bigint id PK
        varchar email UK
        varchar token_hash UK
        timestamp caduca
    }
    SUPERCUOTA {
        bigint id PK
        bigint evento_id FK
        varchar resultado
        numeric cuota
        numeric importe_maximo
        timestamp hasta
        timestamp creada
    }
    CUOTA_HISTORICA {
        bigint id PK
        bigint evento_id FK
        timestamp fecha
        numeric cuota_local
        numeric cuota_empate
        numeric cuota_visitante
    }
    RETO {
        bigint id PK
        bigint version
        bigint retador_id FK
        bigint retado_id FK
        bigint evento_id FK
        varchar pronostico_retador
        varchar pronostico_retado
        numeric importe
        varchar estado
        bigint ganador_id FK
        timestamp creado
    }
    BLOQUEO_LIGA {
        bigint id PK
        bigint liga_id FK
        bigint creador_id FK
        bigint objetivo_id FK "null si es a toda la liga"
        bigint evento_id FK
        varchar alcance
        varchar destinatario_key
        timestamp creada
    }
    QUINIELA {
        bigint id PK
        bigint version
        varchar nombre
        numeric precio
        numeric comision
        varchar estado
        timestamp creada
    }
    PARTIDO_QUINIELA {
        bigint id PK
        bigint quiniela_id FK
        bigint evento_id FK
        integer orden
    }
    BOLETO_QUINIELA {
        bigint id PK
        bigint quiniela_id FK "único por quiniela y usuario"
        bigint usuario_id FK
        varchar pronosticos
        numeric pagado
        integer aciertos
        numeric premio
        boolean devuelto
        timestamp fecha
    }
    EQUIPO_FANTASY {
        bigint id PK
        bigint version
        bigint usuario_id FK "único"
        varchar nombre
        timestamp creado
    }
    FICHAJE_FANTASY {
        bigint id PK
        bigint equipo_id FK
        bigint jugador_id FK "null si ya no está en la plantilla"
        bigint club_id FK
        varchar nombre_jugador
        varchar posicion
        numeric precio
        timestamp desde
        timestamp hasta
    }
    ALERTA_CUOTA {
        bigint id PK
        bigint usuario_id FK
        bigint evento_id FK
        varchar resultado
        numeric cuota
        timestamp creada
        timestamp avisada
    }
    EQUIPO_FAVORITO {
        bigint id PK
        bigint usuario_id FK "único por usuario y equipo"
        bigint equipo_id FK
    }
    TAREA_REALIZADA {
        varchar nombre PK
        timestamp ultima
    }
    PERSISTENT_LOGINS {
        varchar series PK "un navegador recordado"
        varchar username "email del usuario, sin clave ajena"
        varchar token
        timestamp last_used
        timestamp created_at
        varchar user_agent
    }
```

`equipo_competiciones` (equipo_id, competiciones_id) es la tabla intermedia de la relación entre EQUIPO y COMPETICION. Hay tablas sin relaciones: las de una sola fila (`limites`, `configuracion_casino`, `configuracion_cripto`), `registro_pendiente`, `tarea_realizada` (cuándo se hizo por última vez cada tarea programada, para no repetirla) y `persistent_logins` (los navegadores recordados de Spring Security, HU-115, que se pueden cerrar uno a uno).

## 8. Despliegue y recorrido de una petición

Cómo está publicada la aplicación (diciembre de 2026) y por qué capas pasa cada petición antes de llegar a un controlador. Los pasos para publicarla están en el [README](../../README.md#publicarla-en-internet-servidor-permanente-y-gratuito).

```mermaid
flowchart LR
    navegador["Navegador"]

    subgraph github [GitHub]
        repo["Repositorio riverri/Better-Web-de-Apuestas<br/>rama main"]
        ci["GitHub Actions · CI<br/>build · postgresql · accesibilidad · mutacion"]
        wiki["GitHub Actions · Wiki<br/>publica docs/wiki y estos diagramas"]
        vigilancia["GitHub Actions · Vigilancia<br/>cada hora; si no responde, abre un issue"]
        dependabot["Dependabot<br/>un PR al mes por dependencia nueva"]
    end

    subgraph render [Render · plan gratuito · imagen Docker con caché de clases]
        direction TB
        id["IdPeticion<br/>X-Request-Id en la respuesta y en el registro"]
        seguridad["Spring Security<br/>sesión, roles, CSRF, cabeceras CSP"]
        limite["LimitePeticiones<br/>registro y recuperar: 10 cada 15 min por IP"]
        controladores["Controladores · servicios · repositorios"]
        tareas["Tareas programadas<br/>sincronización, cripto, alertas, resumen semanal,<br/>limpieza (blackjack, registros), keep-alive"]
        id --> seguridad --> limite --> controladores
        tareas --> controladores
    end

    neon[("Neon<br/>PostgreSQL")]
    futbol["football-data.org<br/>partidos y resultados"]
    coingecko["CoinGecko<br/>precios de criptomonedas"]
    correo["Servidor de correo<br/>(Brevo por el puerto 2525)"]

    navegador -->|HTTPS| id
    vigilancia -->|GET /actuator/health| id
    controladores -->|JDBC| neon
    tareas -->|HTTPS| futbol
    tareas -->|HTTPS| coingecko
    controladores -->|SMTP| correo
    tareas -->|GET /ping cada 10 min| id
    repo --> ci
    repo --> wiki
    dependabot --> repo
    repo -->|al fusionar en main| render
```

- **Orden de los filtros:** `IdPeticion` va el primero para que también las líneas de Spring Security lleven el identificador. `LimitePeticiones` va después de Spring Security, así que una petición sin token CSRF se rechaza antes de contar.
- **Vigilancia:** un trabajo de GitHub Actions pide `/actuator/health` cada hora y abre un issue si la web no responde; sustituye a UptimeRobot.
- **Keep-alive:** la propia aplicación se pide `/ping` por su dirección pública, entrando como cualquier otra petición, para que Render no la apague tras 15 minutos sin visitas (RNF-01).
- **Correo:** el plan gratuito de Render no deja salir por los puertos 25, 465 ni 587; ver la [ADR 0006](../decisiones/0006-correo-en-render.md).
