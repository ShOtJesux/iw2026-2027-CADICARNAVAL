package es.uca.iw.carnaval.sorteo;

import es.uca.iw.carnaval.edicion.Fase;
import es.uca.iw.carnaval.edicion.FaseRepository;
import es.uca.iw.carnaval.edicion.NombreCategoria;
import es.uca.iw.carnaval.edicion.NombreFase;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SesionService {

    private final FaseRepository fases;
    private final SesionRepository sesiones;

    public SesionService(FaseRepository fases, SesionRepository sesiones) {
        this.fases = fases;
        this.sesiones = sesiones;
    }

    @Transactional
    public void anadirSesion(Long edicionId, NombreCategoria categoria, NombreFase nombreFase, LocalDateTime fechaHora) {

        //Error si no indica la fecha y hora
        if (fechaHora == null) {
            throw new IllegalArgumentException("Indica la fecha y hora de la sesión.");
        }

        //Guardamos las fases de cada modalidad
        List<Fase> fasesPorModalidad = fases.findByNombreAndModalidadCategoriaNombreAndModalidadCategoriaEdicionId(nombreFase, categoria, edicionId);

        //No existe la edición
        if (fasesPorModalidad.isEmpty()) {
            throw new IllegalArgumentException("La edición no existe.");
        }

        //La sesión tiene que ser del año de la edición
        int anio = fasesPorModalidad.getFirst().getModalidad().getCategoria().getEdicion().getAnio();
        if (fechaHora.getYear() != anio) {
            throw new IllegalArgumentException("La sesión debe ser del año de la edición.");
        }

        //No puede haber dos sesiones a la misma hora
        if (sesiones.findFirstByFechaHoraAndFasesModalidadCategoriaEdicionId(fechaHora, edicionId).isPresent()) {
            throw new IllegalArgumentException("Esa hora ya está ocupada.");
        }

        //Crea la sesión con sus cuatro modalidades
        Sesion sesion = new Sesion(fechaHora);
        sesion.getFases().addAll(fasesPorModalidad);
        sesiones.save(sesion);
    }

    public List<Sesion> listarSesiones(Long edicionId, NombreCategoria categoria, NombreFase nombreFase) {
        Fase primera = fases.findByNombreAndModalidadCategoriaNombreAndModalidadCategoriaEdicionId(nombreFase, categoria, edicionId).getFirst();
        return sesiones.findByFasesIdOrderByFechaHora(primera.getId());
    }
}