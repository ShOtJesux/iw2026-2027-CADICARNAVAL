package es.uca.iw.carnaval.agrupacion;

import es.uca.iw.carnaval.usuario.Usuario;
import jakarta.persistence.*;

@Entity
@Table(name = "agrupaciones")
public class Agrupacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Column(nullable = false)
    private String nombre;

    protected Agrupacion() {
    }

    public Agrupacion(String nombre, Usuario usuario) {
        this.nombre = nombre;
        this.usuario = usuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String getNombre() {
        return nombre;
    }

    public Long getId() {
        return id;
    }

}
