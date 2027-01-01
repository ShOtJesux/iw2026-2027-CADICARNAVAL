# Instrucciones para agentes

Reglas del proyecto para los asistentes de IA. Valen para cualquier herramienta y se actualizan con el proyecto.

## Proyecto

- Aplicación web para el concurso del Carnaval de Cádiz: Java 21, Spring Boot, Vaadin y Spring Data JPA.
- Se construye con Maven mediante el wrapper (`./mvnw`, en Windows `.\mvnw.cmd`).
- Antes de proponer cambios, leer el issue correspondiente y `docs/requisitos.md` (requisitos y modelo conceptual).

| Acción | Comando |
| --- | --- |
| Arrancar la aplicación | `./mvnw spring-boot:run` |
| Ejecutar las pruebas | `./mvnw test` |
| Construir y comprobar todo | `./mvnw verify` |

## Convenciones

- Nombres del dominio, textos de la interfaz y documentación en español.
- Un paquete por concepto del dominio dentro de `es.uca.iw.carnaval` (por ejemplo `usuario`, `registro`).
- Las vistas solo muestran y recogen datos; la lógica y las validaciones van en el servicio.
- Dependencias inyectadas por constructor.
- Cada funcionalidad lleva pruebas automáticas, también con datos no válidos y valores límite. Se escriben con JUnit, en el mismo paquete que la clase probada y con el sufijo `Test`; las vistas se prueban con `SpringBrowserlessTest`.
- Documentación en Markdown en `docs/`, actualizada en la misma rama que el código.
- Una rama por issue (`nº-nombre`) y commits semánticos (`feat:`, `fix:`, `docs:`, `test:`, `ci:`).

## Límites

- No hacer commit, push ni merge: el equipo revisa y confirma los cambios.
- No modificar el historial de Git.
- No leer ni escribir credenciales, claves o ficheros `.env`.
- Trabajar solo con la base de datos local (H2 en memoria); no ejecutar nada contra bases de datos compartidas ni contra el entorno de AWS.
- No añadir dependencias ni cambiar versiones del `pom.xml` sin acuerdo del equipo.
- No inventar requisitos: salen del cliente. Si falta información, preguntar.
- No borrar ni desactivar pruebas para que la construcción pase.

## Revisión humana

- Todo lo generado entra por pull request y lo aprueba otro integrante, como cualquier otro cambio.
- Quien firma el commit responde del contenido, y cada integrante debe poder explicar y modificar cualquier parte del código.
- El uso de IA se declara en `docs/uso-ia.md`.
