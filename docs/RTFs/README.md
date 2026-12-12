# Revisiones técnicas formales (RTF)

En esta carpeta van las actas de las **revisiones técnicas formales** del proyecto: reuniones en las que el equipo revisa un producto de trabajo concreto (historias de usuario, código, pruebas, diseño o documentación) para encontrar errores antes de darlo por bueno.

Cada revisión va en la carpeta del grupo con el que se hizo (`GoodReads`, `PlanificadorEstudios`, `RENFE` y `Taller`; la revisión interna está en `Taller`), y cada archivo lleva la fecha y lo que se revisa en el nombre. Por ejemplo, `2026-11-27-historias-de-usuario.md`. Se puede copiar la plantilla de abajo.

## Actas

| Fecha | Qué se revisó | Quién revisó | Dictamen | Documentos |
|---|---|---|---|---|
| 27/11/2026 | Documentación de requisitos, gestión de riesgos y proceso de trabajo (`main`, commit `c21b72d`) | Grupo Taller (Por nuestra parte, Carlos Jurado)) | Aceptado con cambios (21/27) | [Acta](Taller/2026-11-27-acta-rtf.pdf) · [Informe completo](Taller/Informe%20Completo.pdf) · [Seguimiento de los compromisos](Taller/2026-11-27-seguimiento.md) |
| 28/11/2026 | Revisión técnica interna: requisitos, proceso, historial de Git, configuración y código (`main`, commit `7ef7f34`) | Jing Li (del equipo) | Aceptado con modificaciones (15 defectos: 3 altos) | [Seguimiento de los defectos](Taller/2026-11-28-seguimiento-revision-interna.md) |
| 28/11/2026 | Historias de usuario y gestión de riesgos (estado del 27/11) | Grupo GoodReads (Por nuestra parte, Carlos Jurado) | Sin dictamen en el informe ya que estamos a la espera de que se acepte el acta que elaboramos; se propone aceptar con modificaciones | [Informe](GoodReads/Revisi%C3%B3n%20grupo%203%20%285%29.pdf) · [Acta y seguimiento](GoodReads/2026-11-28-acta-rtf-goodreads.md). [Informe preliminar](GoodReads/Informe%20de%20GoodReads%20antes%20de%20los%20comentarios.pdf) * |

*Se incluye tanto el informe preliminar que llevó el grupo a la reunión, como el que redactaron después de la reunión incluyendo las sugerencias que señaló nuestro grupo durante la misma.
  
 **Nota** El acta del grupo del taller sigue el formato que utiliza ese grupo para hacer las actas y no el señalado más abajo, por mutuo acuerdo.
 
## RTF que hemos hecho a otros equipos

| Fecha | Proyecto revisado | Revisores | Dictamen | Documentos |
|---|---|---|---|---|
| 26/11/2026 | Renfe (Sergio Vázquez y Rodrigo Antequera) | Carlos Jurado y Carlos Martín-Salas | Aceptada con cambios sin necesidad de una reunion posterior | [RTF](RENFE/RTF%20-%20Renfe.md) · [Acta](RENFE/Acta_%20RFT_RENFE.md) |
| 29–30/11/2026 | Planificador de Estudios (Grupo 6, commit `6169443`) | David Peñaranda y Jaime Martin | Aceptar con modificaciones, sin nueva RTF | [Informe](PlanificadorEstudios/2026-11-29-rtf-planificador-de-estudios.pdf) · [Acta de la reunión](PlanificadorEstudios/2026-11-30-acta-rtf-planificador-de-estudios.md) |

## Plantilla del acta

```markdown
# RTF · <producto revisado>

| | |
|---|---|
| **Fecha y duración** | dd/mm/aaaa · hh:mm a hh:mm (como mucho, 2 horas) |
| **Producto revisado** | Archivo, carpeta o pull request, con su versión (commit) |
| **Autor del producto** | |
| **Jefe de la revisión** | |
| **Revisores** | |
| **Secretario** | Quien escribe este acta |

## Errores encontrados

| # | Dónde | Descripción | Gravedad (grave o menor) | Responsable | Corregido en |
|---|---|---|---|---|---|
| 1 | | | | | |

## Decisión

- [ ] Se acepta sin cambios
- [ ] Se acepta cuando se corrijan los errores menores (no hace falta otra revisión)
- [ ] Se rechaza: hay errores graves y hay que volver a revisarlo

## Seguimiento

Quién comprueba las correcciones y cuándo.
```
