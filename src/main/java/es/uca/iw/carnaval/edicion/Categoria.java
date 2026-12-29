package es.uca.iw.carnaval.edicion;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "edicion_id")
    private Edicion edicion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NombreCategoria nombre;

    protected Categoria() {
    }

    public Categoria(Edicion edicion, NombreCategoria nombre) {
        this.edicion = edicion;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public Edicion getEdicion() {
        return edicion;
    }

    public NombreCategoria getNombre() {
        return nombre;
    }
}