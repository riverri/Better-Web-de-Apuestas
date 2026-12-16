# Cómo publicar la release v1.0

Pasos para cerrar el issue [#189](https://github.com/riverri/Better-Web-de-Apuestas/issues/189): los tags de los sprints, el tag `v1.0` y la release con las [notas de la versión](notas-v1.0.md) y la memoria. Los ejecuta una persona del equipo con permiso de escritura, en su ordenador, con `git` y [`gh`](https://cli.github.com/) (`gh auth login` la primera vez).

Los tags no pasan por pull request: la protección de `main` no les afecta. Un tag no cambia ningún archivo, así que crear los seis no vuelve a desplegar la web.

## 1. Antes de empezar

Todo lo que entra en la entrega tiene que estar ya fusionado en `main`, incluida esta carpeta `docs/release/`. El tag `v1.0` se pone sobre el último commit de `main`: lo que se fusione después queda fuera de la release.

Actualizar la copia local:

```bash
git switch main
```

```bash
git pull --ff-only origin main
```

Comprobar que no hay cambios sin subir (no tiene que salir nada):

```bash
git status --short
```

## 2. Comprobar que la CI de `main` está en verde

Anotar el commit de `main`:

```bash
git rev-parse origin/main
```

Ver la última ejecución de la CI en `main`. Tiene que ser de ese mismo commit (`headSha`) y con `conclusion` igual a `success`:

```bash
gh run list --repo riverri/Better-Web-de-Apuestas --branch main --workflow CI --limit 1 --json headSha,status,conclusion,url
```

Ver todas las comprobaciones de ese commit: `build`, `postgresql`, `mutacion` y `accesibilidad` son de la CI, `publicar` es la wiki y `comprobar` es la vigilancia de la web. Todas en `success`:

```bash
gh api repos/riverri/Better-Web-de-Apuestas/commits/main/check-runs --jq '.check_runs[] | "\(.name): \(.conclusion)"'
```

Si la CI sigue en marcha, esperar a que termine (pide elegir la ejecución):

```bash
gh run watch --repo riverri/Better-Web-de-Apuestas
```

Si algo está en rojo, no se publica: se arregla con un pull request y se vuelve a este paso. Opcional, lo mismo en local (tarda unos 5 minutos):

```bash
./mvnw -B verify
```

## 3. Tags de los sprints

Cada tag va sobre el último commit de `main` (historia principal, `--first-parent`) dentro de las fechas del acta de su sprint:

| Tag | Sprint | Commit | Fecha del commit | Asunto |
|---|---|---|---|---|
| `sprint-1` | 19/09 – 3/10 | `10cf7c8ef22166120e00c728836ce1eaa9b0bfe0` | 02/10/2026 13:15 | Merge pull request #30 |
| `sprint-2` | 3/10 – 17/10 | `383b2be5a142b9f92c8cbb47c6ca9920e78972fb` | 16/10/2026 22:43 | Update priority for user stories in documentation |
| `sprint-3` | 21/10 – 3/11 | `5054a6b731562d36552951c5bed5dc2779d46467` | 03/11/2026 10:46 | Merge pull request #98 |
| `sprint-4` | 4/11 – 17/11 | `387b767a596ea6e94c31e974bc4490e3e57493b4` | 17/11/2026 19:04 | Merge pull request #118 |
| `sprint-5` | 18/11 – 1/12 | `2cb6fc2d66c751efa50084e9d3102e1b0ec45364` | 30/11/2026 23:22 | presentacion 5 hecha |

Notas:
- El siguiente commit al de `sprint-1` es la fusión del PR #33, el 04/10 a las 00:05 (hora de Madrid): ya es del Sprint 2, y su acta lo recoge.
- Entre el Sprint 2 y el 3 hay 8 commits del 19 y el 20/10 (presentación, prioridades y modelo de estimación). Quedan dentro de `sprint-3`.

Comprobar que no existe ya ninguno de los tags (no tiene que salir nada):

```bash
git ls-remote --tags origin
```

Crear los cinco tags (anotados, con su mensaje):

```bash
git tag -a sprint-1 10cf7c8ef22166120e00c728836ce1eaa9b0bfe0 -m "Sprint 1 (19/09 – 3/10): último commit de main dentro del sprint"
```

```bash
git tag -a sprint-2 383b2be5a142b9f92c8cbb47c6ca9920e78972fb -m "Sprint 2 (3/10 – 17/10): último commit de main dentro del sprint"
```

```bash
git tag -a sprint-3 5054a6b731562d36552951c5bed5dc2779d46467 -m "Sprint 3 (21/10 – 3/11): último commit de main dentro del sprint"
```

```bash
git tag -a sprint-4 387b767a596ea6e94c31e974bc4490e3e57493b4 -m "Sprint 4 (4/11 – 17/11): último commit de main dentro del sprint"
```

```bash
git tag -a sprint-5 2cb6fc2d66c751efa50084e9d3102e1b0ec45364 -m "Sprint 5 (18/11 – 1/12): último commit de main dentro del sprint"
```

## 4. Tag de la versión final

Sobre el `main` que se acaba de comprobar en el paso 2:

```bash
git tag -a v1.0 origin/main -m "Better v1.0: entrega final (18/12/2026)"
```

Revisar los seis antes de subirlos (tag, commit, fecha y asunto):

```bash
git for-each-ref refs/tags --format='%(refname:short)  %(*objectname:short)  %(*committerdate:short)  %(*subject)'
```

## 5. Subir los tags

```bash
git push origin sprint-1 sprint-2 sprint-3 sprint-4 sprint-5 v1.0
```

## 6. Crear la release

Con las notas de la versión como texto y la memoria adjunta. `--verify-tag` hace que falle si el tag `v1.0` no está subido, en vez de crearlo en otro commit:

```bash
gh release create v1.0 --repo riverri/Better-Web-de-Apuestas --verify-tag --latest --title "Better v1.0 · Entrega final" --notes-file docs/release/notas-v1.0.md "docs/memoria/memoria.md#Memoria del proyecto (Markdown)"
```

GitHub añade solo el código fuente en `.zip` y `.tar.gz`. Si la memoria se entrega también en PDF, se adjunta después (cambiar la ruta por la del PDF):

```bash
gh release upload v1.0 --repo riverri/Better-Web-de-Apuestas "docs/memoria/memoria.pdf#Memoria del proyecto (PDF)"
```

## 7. Comprobar

```bash
gh release view v1.0 --repo riverri/Better-Web-de-Apuestas
```

- La release sale como *Latest* en https://github.com/riverri/Better-Web-de-Apuestas/releases, con la memoria entre los archivos.
- En las notas, los enlaces de la tabla de sprints abren cada tag.
- Marcar las tres casillas del issue #189 y cerrarlo. En la memoria, la fila **Release** del apartado 2.8 deja de estar «pendiente».

## Si algo sale mal

Un tag mal puesto que **todavía no se ha subido** se borra y se vuelve a crear:

```bash
git tag -d sprint-3
```

Si ya está subido, se borra también en GitHub antes de repetirlo (cambiar el nombre por el del tag equivocado). No hacerlo con `v1.0` una vez creada la release sin borrar antes la release:

```bash
git push origin --delete sprint-3
```

Para corregir solo el texto de la release, sin tocar el tag:

```bash
gh release edit v1.0 --repo riverri/Better-Web-de-Apuestas --notes-file docs/release/notas-v1.0.md
```
