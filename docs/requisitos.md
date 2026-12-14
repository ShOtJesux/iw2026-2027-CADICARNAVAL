# Requisitos

## Modelo conceptual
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
        AGRUPACION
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
    
    class NombreFase    { 
        <<enumeration>>
        PRELIMINARES
        CUARTOS
        SEMIFINALES
        FINAL
    }
    
```
### Supuestos
- De cada integrante solo guardamos nombre y fecha de nacimiento.
- La edad se calcula a partir de la fecha de nacimiento.
- La puntuación total de una agrupación es la suma de sus puntuaciones parciales de las fases anteriores.
- En una sesión pueden actuar agrupaciones de distintas modalidades y categorías, pero la misma agrupación no puede actuar dos veces en la misma sesión.

### Pendiente
- Letra, Inscripción, Autor, Premio, Jurado

### Preguntas para el cliente
- ¿Qué límites de edad se aplican a cada categoría?
- ¿Hacen falta más roles aparte del administrador y el de agrupación, para el jurado y el personal municipal?