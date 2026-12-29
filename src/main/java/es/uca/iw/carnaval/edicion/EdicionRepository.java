package es.uca.iw.carnaval.edicion;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EdicionRepository extends JpaRepository<Edicion, Long> {
    boolean existsByAnio(int anio);
    boolean existsByAnioAndIdNot(int anio, Long id);
}