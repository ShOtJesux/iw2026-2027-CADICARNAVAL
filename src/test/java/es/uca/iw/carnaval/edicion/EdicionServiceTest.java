package es.uca.iw.carnaval.edicion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.Year;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class EdicionServiceTest {

    @Autowired
    private EdicionService servicio;
    @Autowired
    private CategoriaRepository categorias;
    @Autowired
    private ModalidadRepository modalidades;
    @Autowired
    private FaseRepository fases;
    @Autowired
    private EntityManager em;

    @Test
    void generaEstructura() {
        long c = categorias.count();
        long m = modalidades.count();
        long f = fases.count();

        servicio.crear(edicion(2040));

        assertEquals(c + 3, categorias.count());
        assertEquals(m + 12, modalidades.count());
        assertEquals(f + 48, fases.count());
    }

    @Test
    void rechazaAnioRepetido() {
        servicio.crear(edicion(2041));

        assertThrows(IllegalArgumentException.class, () -> servicio.crear(edicion(2041)));
    }

    @Test
    void rechazaFechasMalas() {
        LocalDate dia = LocalDate.of(2042, 1, 10);

        rechaza(new Edicion(2042, null, dia, 40));
        rechaza(new Edicion(2042, dia, null, 40));
        rechaza(new Edicion(2042, dia, dia.minusDays(1), 40));
        rechaza(new Edicion(2042, LocalDate.of(2043, 1, 10), LocalDate.of(2043, 1, 31), 40));
        rechaza(new Edicion(2042, LocalDate.of(2042, 1, 10), LocalDate.of(2043, 1, 31), 40));
    }

    @Test
    void aceptaInscripcionEnAnioAnterior() {
        Edicion creada = servicio.crear(new Edicion(
                2052,
                LocalDate.of(2051, 12, 15),
                LocalDate.of(2052, 1, 15),
                40));

        assertEquals(2052, creada.getAnio());
    }

    @Test
    void rechazaFechasPosterioresAlAnio() {
        LocalDate inicioOk = LocalDate.of(2042, 1, 10);

        rechaza(new Edicion(2042, LocalDate.of(2043, 1, 10), LocalDate.of(2043, 1, 20), 40));
        rechaza(new Edicion(2042, inicioOk, LocalDate.of(2043, 1, 1), 40));
    }

    @Test
    void noEditaConFechasDeOtroAnio() {
        Edicion edicion = servicio.crear(edicion(2051));
        desconectar();

        edicion.setInicioInscripcion(LocalDate.of(2052, 1, 10));
        edicion.setFinInscripcion(LocalDate.of(2052, 1, 31));

        assertThrows(IllegalArgumentException.class, () -> servicio.editar(edicion));
    }

    @Test
    void rechazaPorcentajeMalo() {
        LocalDate dia = LocalDate.of(2043, 1, 10);

        rechaza(new Edicion(2043, dia, dia, -1));
        rechaza(new Edicion(2043, dia, dia, 101));
    }

    @Test
    void aceptaLimites() {
        LocalDate dia = LocalDate.of(2044, 1, 10);

        servicio.crear(new Edicion(2044, dia, dia, 0));
        servicio.crear(new Edicion(2045, dia, dia, 100));
    }

    @Test
    void guardaCambios() {
        Edicion edicion = servicio.crear(edicion(2046));
        desconectar();

        edicion.setPorcentajeClasificacion(60);
        servicio.editar(edicion);
        desconectar();

        assertEquals(60, em.find(Edicion.class, edicion.getId()).getPorcentajeClasificacion());
    }

    @Test
    void noEditarAnioOcupado() {
        servicio.crear(edicion(2047));
        Edicion otra = servicio.crear(edicion(2048));
        desconectar();

        otra.setAnio(2047);

        assertThrows(IllegalArgumentException.class, () -> servicio.editar(otra));
    }

    @Test
    void noCrearConFechaAnterior() {
        Edicion edicion = new Edicion(
            Year.now().getValue(),
            LocalDate.now().minusDays(5),
            LocalDate.now().minusDays(1),
            50.0
        );

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> servicio.crear(edicion));

        assertEquals("Las fechas de inscripción no pueden ser anteriores a la fecha actual.", ex.getMessage());
    }

    @Test
    void noEditarAnioConInscripcionComenzada() {
        Edicion edicion = edicionConInscripcionIniciada(Year.now().getValue(), 40);
        desconectar();

        edicion.setAnio(Year.now().getValue() + 1);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> servicio.editar(edicion));
        assertEquals("No se puede modificar el año una vez iniciado el plazo de inscripción.", ex.getMessage());
    }

    @Test
    void noEditarInicioInscripcionConInscripcionComenzada() {
        Edicion edicion = edicionConInscripcionIniciada(Year.now().getValue() + 1, 40);
        desconectar();

        edicion.setInicioInscripcion(LocalDate.now().minusDays(2));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> servicio.editar(edicion));
        assertEquals("No se puede modificar la fecha de inicio una vez iniciado el plazo de inscripción.", ex.getMessage());
    }

    @Test
    void permiteEditarFechaFinYPorcentajeSiComenzoInscripcion() {
        Edicion edicion = edicionConInscripcionIniciada(Year.now().getValue() + 1, 40);
        desconectar();

        LocalDate nuevoFin = LocalDate.now().plusDays(10);
        edicion.setFinInscripcion(nuevoFin);
        edicion.setPorcentajeClasificacion(65);

        servicio.editar(edicion);
        desconectar();

        Edicion guardada = em.find(Edicion.class, edicion.getId());
        assertEquals(nuevoFin, guardada.getFinInscripcion());
        assertEquals(65, guardada.getPorcentajeClasificacion());
    }

    @Test
    void noEditarAFechasPasadasSiInscripcionNoHaEmpezado() {
        Edicion edicion = servicio.crear(edicion(2049));
        desconectar();

        edicion.setInicioInscripcion(LocalDate.now().minusDays(1));

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> servicio.editar(edicion));
        assertEquals("Las fechas de inscripción no pueden ser anteriores a la fecha actual.", ex.getMessage());
    }

    private Edicion edicionConInscripcionIniciada(int anio, double porcentaje) {
        LocalDate hoy = LocalDate.now();
        Edicion edicion = new Edicion(anio, hoy.minusDays(5), hoy.plusDays(5), porcentaje);
        em.persist(edicion);
        em.flush();
        return edicion;
    }

    private void rechaza(Edicion edicion) {
        assertThrows(IllegalArgumentException.class, () -> servicio.crear(edicion));
    }

    private void desconectar() {
        em.flush();
        em.clear();
    }

    private Edicion edicion(int anio) {
        return new Edicion(anio, LocalDate.of(anio, 1, 10), LocalDate.of(anio, 1, 31), 40);
    }
}