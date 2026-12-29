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
@Table(name = "fases")
public class Fase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "modalidad_id")
    private Modalidad modalidad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NombreFase nombre;

    protected Fase() {
    }

    public Fase(Modalidad modalidad, NombreFase nombre) {
        this.modalidad = modalidad;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public Modalidad getModalidad() {
        return modalidad;
    }

    public NombreFase getNombre() {
        return nombre;
    }
}