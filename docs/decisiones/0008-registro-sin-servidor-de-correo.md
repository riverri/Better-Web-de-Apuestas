# 0008 · Registro sin confirmar el correo mientras no haya servidor de correo

**Estado:** ACEPTADA (28/11/2026). Resuelve el defecto B-01 de la revisión técnica interna.

## Contexto
- Desde el 23/11 ([#167](https://github.com/riverri/IS1/pull/167)), una cuenta nueva solo se crea al confirmar el enlace que llega por correo (HU-11, CA-11.1).
- En Render, el correo depende de las variables `MAIL_*` y de que Brevo conecte por el puerto 2525 ([decisión 0006](0006-correo-en-render.md)). Si no están configuradas, el enlace no sale y **nadie puede registrarse**.
- Por eso, el mismo 23/11 se añadió un registro auxiliar ([#170](https://github.com/riverri/IS1/pull/170)) que crea la cuenta ya verificada, sin correo, y se activó en producción. No tenía límite de envíos, historia ni decisión escrita.

## Decisión
- El registro auxiliar es un **plan B**: solo existe mientras la web **no tiene servidor de correo** (`MAIL_HOST` vacío). En cuanto se configura `MAIL_HOST`, `/registro` vuelve a pedir confirmar el correo y `/registro-auxiliar` lleva a `/registro`, aunque esté habilitado. Se puede quitar del todo con `REGISTRO_AUXILIAR=false`.
- Tiene el **mismo límite de envíos por IP** que el registro normal ([decisión 0005](0005-cabeceras-y-limite-de-envios.md)): como mucho 10 cada 15 minutos.
- Queda como criterio de la historia de registro: **CA-11.5**, con sus pruebas.

## Alternativas descartadas
- **Quitarlo en producción ya:** si el correo de Render no funciona, la web se queda sin registro, también para la demo.
- **Dejarlo como estaba:** permitía crear cuentas en masa, cada una con su saldo de bienvenida, y no se apagaba al configurar el correo.

## Consecuencias
- Mientras no haya correo, quien se registra no demuestra que el correo es suyo: alguien podría usar un correo ajeno. Se acepta solo mientras dura el plan B, porque las moneditas no son dinero real y el registro tiene límite.
- Configurar `MAIL_HOST` en Render (decisión 0006) cierra el plan B sin tocar el código.
