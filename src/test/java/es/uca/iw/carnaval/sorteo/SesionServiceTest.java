package es.uca.iw.carnaval.sorteo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import es.uca.iw.carnaval.edicion.Edicion;
import es.uca.iw.carnaval.edicion.EdicionService;
import es.uca.iw.carnaval.edicion.NombreCategoria;
import es.uca.iw.carnaval.edicion.NombreFase;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class SesionServiceTest {

    @Autowired SesionService servicio;
    @Autowired EdicionService ediciones;

    @Test
    void anadirSesionLaAsignaALasCuatroModalidades() {
        Edicion edicion = ediciones.crear(new Edicion(2062,
                LocalDate.of(2062, 1, 1), LocalDate.of(2062, 1, 10), 50));
        LocalDateTime lunes = LocalDateTime.of(2062, 2, 6, 20, 0);

        servicio.anadirSesion(edicion.getId(), NombreCategoria.ADULTO, NombreFase.PRELIMINARES, lunes);

        List<Sesion> sesiones = servicio.listarSesiones(edicion.getId(), NombreCategoria.ADULTO, NombreFase.PRELIMINARES);
        assertEquals(1, sesiones.size());
        assertEquals(4, sesiones.getFirst().getFases().size());

        //Otra categoría a la misma hora
        assertThrows(IllegalArgumentException.class, () -> servicio.anadirSesion(edicion.getId(), NombreCategoria.JUVENIL, NombreFase.PRELIMINARES, lunes));

        //Fecha de un año distinto al de la edición
        assertThrows(IllegalArgumentException.class, () -> servicio.anadirSesion(edicion.getId(), NombreCategoria.ADULTO, NombreFase.PRELIMINARES, lunes.minusYears(1)));
    }
}