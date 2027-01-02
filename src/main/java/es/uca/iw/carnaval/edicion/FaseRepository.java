package es.uca.iw.carnaval.edicion;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FaseRepository extends JpaRepository<Fase, Long> {
    List<Fase> findByNombreAndModalidadCategoriaNombreAndModalidadCategoriaEdicionId(NombreFase nombre, NombreCategoria categoria, Long edicionId);
}