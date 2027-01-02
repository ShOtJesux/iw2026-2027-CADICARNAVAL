package es.uca.iw.carnaval.agrupacion;

import java.util.Optional;

import es.uca.iw.carnaval.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgrupacionRepository extends JpaRepository<Agrupacion, Long> {

    Optional<Agrupacion> findByUsuario(Usuario usuario);
}
