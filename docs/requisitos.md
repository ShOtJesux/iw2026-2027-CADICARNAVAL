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
    Actuacion "1" -- "0..*" Puntuacion: recibe
    Agrupacion "1" -- "0..*" Integrante: esta formada por
    Usuario "1" -- "0..1" Agrupacion: gestiona
```