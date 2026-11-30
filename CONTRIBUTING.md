# Trabajo en equipo y GitFlow

La historia del proyecto se construye con cambios reales y revisiones entre los dos integrantes.

- `main`: versiones entregadas y etiquetas `v1.0.0`, `v1.1.0`.
- `develop`: integración de las funciones revisadas.
- `feature/*`: una tarea de GitHub por rama, creada desde `develop` actualizado.
- `release/*`: preparación final de cada versión; se integra en `main` y después en `develop`.

## Para cada tarea

1. Acepta la invitación como colaborador del repositorio y clona el proyecto con tu propia cuenta de GitHub.
2. Elige una Issue, comprueba sus criterios de aceptación y actualiza `develop` con `git pull origin develop`.
3. Crea la rama indicada en la Issue (`git switch -c feature/nombre`).
4. Haz commits pequeños de cambios funcionales, por ejemplo `feat: add sports list` o `fix: handle denied location permission`.
5. Compila, ejecuta la app y anota qué has comprobado. Sube la rama con `git push -u origin feature/nombre`.
6. Abre un pull request hacia `develop` y enlaza la Issue. El otro integrante revisa los cambios en su propio equipo y cuenta.
7. Resuelve los comentarios antes de integrar. Conserva las ramas remotas para las capturas de la entrega.

## Reparto previsto

| Integrante | Trabajo inicial | Revisión |
| --- | --- | --- |
| Daniel (`dchd0880-star`) | Portada, lista, formulario e idiomas | PRs de ubicación y Acerca de |
| Álvaro (`AlvaroGarcia77777`) | Ubicación y Acerca de | PRs de Daniel |

La asignación se refleja en las Issues. La aprobación de una PR debe corresponder a quien de verdad ha comprobado sus cambios.
