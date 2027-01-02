package es.uca.iw.carnaval.sorteo;

import es.uca.iw.carnaval.edicion.Fase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "sesiones")
public class Sesion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    @ManyToMany
    @JoinTable(name = "sesiones_fases",
            joinColumns = @JoinColumn(name = "sesion_id"),
            inverseJoinColumns = @JoinColumn(name = "fase_id"))
    private Set<Fase> fases = new HashSet<>();

    protected Sesion() {
    }

    public Sesion(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public Long getId() { return id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public Set<Fase> getFases() { return fases; }
}