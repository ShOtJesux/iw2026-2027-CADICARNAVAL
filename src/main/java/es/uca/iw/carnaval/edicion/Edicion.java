package es.uca.iw.carnaval.edicion;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "ediciones")
public class Edicion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private int anio;

    @Column(nullable = false)
    private LocalDate inicioInscripcion;

    @Column(nullable = false)
    private LocalDate finInscripcion;

    @Column(nullable = false)
    private double porcentajeClasificacion;

    protected Edicion() {
    }

    public Edicion(int anio, LocalDate inicioInscripcion, LocalDate finInscripcion,
            double porcentajeClasificacion) {
        this.anio = anio;
        this.inicioInscripcion = inicioInscripcion;
        this.finInscripcion = finInscripcion;
        this.porcentajeClasificacion = porcentajeClasificacion;
    }

    public Long getId() { return id; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public LocalDate getInicioInscripcion() { return inicioInscripcion; }
    public void setInicioInscripcion(LocalDate inicioInscripcion) { this.inicioInscripcion = inicioInscripcion; }

    public LocalDate getFinInscripcion() { return finInscripcion; }
    public void setFinInscripcion(LocalDate finInscripcion) { this.finInscripcion = finInscripcion; }

    public double getPorcentajeClasificacion() { return porcentajeClasificacion; }
    public void setPorcentajeClasificacion(double porcentajeClasificacion) { this.porcentajeClasificacion = porcentajeClasificacion; }
}