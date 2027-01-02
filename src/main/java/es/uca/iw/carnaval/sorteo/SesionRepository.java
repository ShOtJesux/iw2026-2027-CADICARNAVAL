package es.uca.iw.carnaval.sorteo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.Optional;

public interface SesionRepository extends JpaRepository<Sesion, Long> {
    List<Sesion> findByFasesIdOrderByFechaHora(Long faseId);
    Optional<Sesion> findFirstByFechaHoraAndFasesModalidadCategoriaEdicionId(LocalDateTime fechaHora, Long edicionId);
}