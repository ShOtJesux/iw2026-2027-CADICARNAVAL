package es.uca.iw.carnaval.edicion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;

@SpringBootTest
class EdicionRepositoryTest {

    @Autowired
    private EdicionRepository edicionRepository;

    @Test
    void guardaYRecuperaEdicion() {
        Edicion guardada = edicionRepository.saveAndFlush(
            new Edicion(2031, LocalDate.of(2031, 1, 10), LocalDate.of(2031, 1, 31), 40.0));

        assertNotNull(guardada.getId());
        Edicion recuperada = edicionRepository.findById(guardada.getId()).orElseThrow();
        assertEquals(2031, recuperada.getAnio());
        assertEquals(LocalDate.of(2031, 1, 31), recuperada.getFinInscripcion());
        assertEquals(40.0, recuperada.getPorcentajeClasificacion());
    }

    @Test
    void rechazaAnioRepetido() {
        edicionRepository.saveAndFlush(
            new Edicion(2032, LocalDate.of(2032, 1, 10), LocalDate.of(2032, 1, 31), 40.0));

        assertThrows(DataIntegrityViolationException.class, () -> edicionRepository.saveAndFlush(
            new Edicion(2032, LocalDate.of(2032, 2, 1), LocalDate.of(2032, 2, 15), 50.0)));
    }
}