# Requisitos del sistema

## 1. Contexto y alcance
Sistema web para la gestión del **Concurso Oficial de Agrupaciones del Carnaval de Cádiz** y la conservación de su memoria histórica.

El alcance acordado para la entrega final (`v1.0`, **07.01.2027**) cubre el núcleo funcional de gestión de ediciones, registro y acceso de usuarios, gestión e inscripciones de agrupaciones, sorteo, puntuaciones y publicación de resultados. Las funcionalidades de archivo histórico avanzado, repertorio y perfil ampliado quedan marcadas como **ampliación**.

## 2. Decisiones acordadas con el cliente
Tras revisar el backlog inicial y el modelo conceptual, se cierran las siguientes decisiones:
1. **Roles del sistema:** únicamente existen `VISITANTE` (sin autenticación), `USUARIO` (persona registrada que puede o no gestionar una agrupación) y `ADMINISTRADOR`. No existe el rol `AGRUPACION` ni se crean roles separados para jurado ni personal municipal.
2. **Introducción de puntuaciones:** corre a cargo del `ADMINISTRADOR` (historia `#15`).
3. **Archivo histórico y catalogación:** la búsqueda en el histórico (`#23`) y la catalogación de ediciones antiguas (`#25`) son requisitos opcionales de `ampliación`.
4. **Priorización del backlog:** el núcleo operativo se reparte entre Sprint 1 y Sprint 2 (`#1`–`#19`); el resto queda en `ampliación` (`#20`–`#25`).
5. **Ediciones:** hay un único concurso por año.
6. **Estructura:** las categorías, modalidades y fases son siempre las mismas y se generan al crear la edición.
7. **Inscripción:** cada edición tiene fecha de inicio y de fin de inscripción.
8. **Clasificación:** un porcentaje (0 a 100) por edición.

## 3. Roles y usuarios
| Rol | Descripción | Acceso |
| --- | --- | --- |
| **Visitante** | Aficionado, prensa o investigador sin cuenta | Consulta pública de resultados, clasificaciones y (en ampliación) histórico, repertorio y calendario |
| **Usuario** | Persona registrada que puede o no gestionar una agrupación | Registro, inicio de sesión y, si gestiona una agrupación, completar sus datos e inscribirla en una edición |
| **Administrador** | Responsable de gestionar el concurso | Crear/editar ediciones, categorías, modalidades y fases; realizar sorteos e introducir puntuaciones |

## 4. Requisitos funcionales (Backlog)

### Núcleo (Sprint 1 y Sprint 2)
- **RF-01 (`#6`):** Registro de un usuario con correo electrónico y contraseña (almacenada con hash BCrypt).
- **RF-02 (`#7`):** Completar los datos de la agrupación gestionada por el usuario (nombre e integrantes).
- **RF-03 (`#8`):** El administrador puede crear y editar una edición del concurso (año, plazos de inscripción, categorías, modalidades y fases).
- **RF-04 (`#12`):** Inicio de sesión para acceder a las funciones de usuario o administrador.
- **RF-05 (`#13`):** Inscripción de una agrupación en una edición indicando su modalidad y categoría por parte del usuario que la gestiona.
- **RF-06 (`#14`):** Sorteo del orden de actuación por fase y sesión por parte del administrador.
- **RF-07 (`#15`):** Introducción de puntuaciones de cada actuación por fase por parte del administrador.
- **RF-08 (`#16`):** Consulta pública de resultados por fase y clasificación.

### Ampliación (opcionales)
- **RF-A1 (`#20`):** Gestión completa de perfil e integrantes por parte del usuario que gestiona la agrupación.
- **RF-A2 (`#21`):** Ficha pública de una agrupación.
- **RF-A3 (`#22`):** Calendario de sesiones.
- **RF-A4 (`#23`):** Búsqueda en el histórico por año, modalidad, autor y premio.
- **RF-A5 (`#24`):** Consulta del repertorio.
- **RF-A6 (`#25`):** Catalogación de ediciones antiguas en el archivo.

## 5. Requisitos no funcionales
- **RNF-01 (Stack tecnológico):** Java 21, Spring Boot 4, Vaadin 25, Apache Maven y base de datos relacional (H2 en desarrollo/pruebas iniciales; preparada para MySQL/MariaDB en producción).
- **RNF-02 (Seguridad):** las contraseñas se almacenan cifradas con `BCrypt` y las rutas de administración y de usuario se protegen con Spring Security (`#12`).
- **RNF-03 (Fiabilidad y pruebas):** las historias se validan con pruebas automáticas ejecutables mediante `./mvnw verify` y revisión por pull request.
- **RNF-04 (Despliegue):** aplicación empaquetada como JAR ejecutable en modo producción de Vaadin y desplegada en AWS Elastic Beanstalk (`#10`).
- **RNF-05 (Integración continua):** verificación automática del proyecto con GitHub Actions (`#9`).

## 6. Modelo conceptual
```mermaid
classDiagram
    Edicion "1" -- "1..*" Categoria: tiene
    Categoria "1" -- "1..*" Modalidad: se divide en
    Modalidad "1" -- "1..*" Fase: se divide en
    Fase "1..*" -- "1..*" Sesion: se programa en
    Sesion "1" -- "1..*" Actuacion: incluye
    Agrupacion "1" -- "0..*" Actuacion: realiza
    Agrupacion "1..*" -- "1..*" Modalidad: participa en
    Actuacion "1" -- "0..*" Puntuacion: recibe
    Agrupacion "1" -- "0..*" Integrante: esta formada por
    Usuario "1" -- "0..1" Agrupacion: gestiona
    
    class Usuario {
        String correo
        String contrasenaHash
        Rol rol
    }
    
    class Edicion {
        int anio 
        LocalDate inicioInscripcion 
        LocalDate finInscripcion
        double porcentajeClasificacion
    }

    class Categoria {
        NombreCategoria nombre
    }

    class Modalidad {
        NombreModalidad nombre
    }

    class Fase {
        NombreFase nombre
    }

    class Agrupacion {
        String nombre
    }
    
    class Integrante {
        String nombre  
        LocalDate fechaNacimiento
    }

    class Sesion {
        LocalDateTime fechaHora
    }

    class Actuacion {
        int orden
    }
    
    class Puntuacion {
        double puntuacionParcial
    }

    class Rol {
        <<enumeration>>
        ADMINISTRADOR
        USUARIO
    }
    
    class NombreCategoria {
        <<enumeration>>
        INFANTIL
        JUVENIL
        ADULTO
    }
    
    class NombreModalidad {
        <<enumeration>>
        COMPARSA
        CORO
        CHIRIGOTA
        CUARTETO
    }
    
    class NombreFase { 
        <<enumeration>>
        PRELIMINARES
        CUARTOS
        SEMIFINALES
        FINAL
    }
```