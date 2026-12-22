# Plan de Proyecto

## 1. Asignación de Roles
* **Product Owner + Desarrollo Backend: (Ricardo Villodres de la Barrera)** Encargado del dominio del negocio (Carnaval de Cádiz) y definición de historias de usuario.
* **Scrum Master + Desarrollo Backend: (Abel David Zamora Acosta)** Encargado de la gestión de la metodología ágil y la coordinación del equipo.
* **Desarrollo Backend (Mayor carga): (Jesús Fernández Carreño)** Dedicación principal a la implementación técnica y lógica de negocio pesada.

---

## 2. Eventos de Scrum
* **Planificación del Sprint (Sprint Planning):** Al inicio de cada sprint (~1 hora). Sesión presencial o por videollamada para seleccionar las historias del *Product Backlog* que pasan al *Sprint Backlog*.
* **Weekly Scrum:** Los jueves en la sesión de prácticas del laboratorio (~15 min), respondiendo: qué hice, qué haré y qué me bloquea; se revisa además la barra de progreso del milestone. Se hace semanal y no diario porque el equipo solo coincide una vez por semana.
* **Revisión y Retrospectiva (Sprint Review & Retrospective):** Al finalizar cada sprint (~30 min). Se comprueba el incremento entregable (la release del sprint), se actualiza la documentación en `docs/` y se analiza qué funcionó, qué no y qué acciones tomamos. Tras cada retrospectiva se actualiza este plan.

---

## 3. Modelo de Trabajo
* **Flujo de ramas (GitHub Flow):**
  * `main`: Código estable e integrado; de él salen las *releases*.
  * `nº-nombre` (ej. `4-actualizar-el-plan-de-proyecto`): una rama por issue, creada desde `main` en el propio issue (*Development → Create a branch*).
* **Revisiones de código (Pull Requests):** Cada rama se integra en `main` mediante una *Pull Request* con `Closes #nº` en la descripción (en borrador mientras siga en curso). Es obligatorio que al menos otro integrante la revise y apruebe antes de fusionarla; al fusionarla, el issue se cierra solo.
* **Convenciones de commits:** Commits semánticos (ej. `feat: añadir módulo de sorteos`, `fix: corregir validación de autoría`, `docs: …`, `test: …`, `ci: …`).
* **Gestión del backlog:**
  * Cada historia de usuario o tarea es un issue de GitHub con sus criterios de aceptación.
  * Etiquetas: `historia`, `técnico`, `documentación`, `ampliación` y story points (`SP 1`, `2`, `3`, `5`, `8`).
  * Story points: esfuerzo relativo, no horas; referencia #6 (registro) = 3. Se vota a la vez y, si hay mucha diferencia, se habla y se vota otra vez.
  * El *Sprint Backlog* es el milestone del sprint, con su objetivo en la descripción.
  * Tablero en GitHub Projects ([Tablero Scrum](https://github.com/users/ShOtJesux/projects/2)): Pendiente → En curso → Revisión (PR abierto) → Hecho (cumple la DoD). Máximo 2 issues por persona a la vez.

---

## 4. Definición de "Done" (Terminado)
Una tarea o historia de usuario se considera completada únicamente si cumple:
1. Cumple los criterios de aceptación de su issue.
2. El código compila correctamente mediante Apache Maven sin errores ni advertencias críticas.
3. Incluye pruebas automáticas asociadas (unitarias o de integración) que pasan con éxito, también en la integración continua (GitHub Actions).
4. Está integrado en `main` tras una *Pull Request* revisada y aprobada por otro miembro.
5. La documentación correspondiente en `docs/` o comentarios técnicos han sido actualizados.
6. Es desplegable y forma parte de la release del sprint.
7. Se declaran y validan las partes asistidas por IA (en cumplimiento de `AGENTS.md`).

En las tareas solo de documentación no aplican los puntos 2 y 3.

---

## 5. Acuerdos del Equipo
* **Comunicación:** WhatsApp para la organización del día a día y Discord para el trabajo colaborativo simultáneo.
* **Herramientas:** GitHub (repositorio, Issues, Projects y Actions para la integración continua), AWS para el despliegue, IntelliJ IDEA y Apache Maven.
* **Resolución de conflictos:** Decisiones técnicas por consenso. En caso de bloqueo, decide el Product Owner o se consulta en tutorías.
* **Uso de IA:** Permitido como asistente de desarrollo. Todo código generado debe ser asumido, comprendido y revisado por quien firma el commit, registrando las herramientas en el repositorio.

---

## 6. Roadmap del Proyecto
El 26.11 se replanificó el proyecto en 2 sprints de 3 semanas. El objetivo de cada sprint está en su milestone de GitHub y cada sprint termina con una release en GitHub.

1. **Hito 0 (Inicio, hasta 04.11):** Redacción conjunta del plan de proyecto (`docs/plan-proyecto.md`) y configuración inicial de la forja (GitHub, Maven y estructura base).
2. **Sprint 1 (26.11–16.12):** El administrador crea una edición con categorías, modalidades y fases; una agrupación se registra; todo en base de datos, desplegado en AWS con integración continua. Release `v0.1` y documentación actualizada.
3. **Sprint 2 (17.12–07.01):** Login por roles, inscripción, sorteo del orden de actuación, puntuaciones y resultados por fase. Versión final con datos de prueba, usuario administrador y documentación completa para el Hito final del 07.01.
4. **Backlog de ampliación (etiqueta `ampliación`):** Perfil e integrantes, ficha pública, calendario, histórico con búsqueda, repertorio y catalogación. Se incorpora a un sprint solo si el objetivo del sprint está cumplido.
