package es.uca.iw.carnaval.edicion;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.Year;

@Service
public class EdicionService {

    private final EdicionRepository ediciones;
    private final CategoriaRepository categorias;
    private final ModalidadRepository modalidades;
    private final FaseRepository fases;

    public EdicionService(EdicionRepository ediciones, CategoriaRepository categorias, ModalidadRepository modalidades, FaseRepository fases) {
        this.ediciones = ediciones;
        this.categorias = categorias;
        this.modalidades = modalidades;
        this.fases = fases;
    }

    public List<Edicion> listar() {
        return ediciones.findAll(Sort.by("anio").descending());
    }

    @Transactional
    public Edicion crear(Edicion edicion) {
        //Comprobamos que los datos introducidos son correctos
        validarCreacion(edicion);

        //Validación correcta, guardamos la edición
        Edicion guardada = ediciones.save(edicion);
        crearEstructura(guardada);

        return guardada;
    }

    @Transactional
    public Edicion editar(Edicion edicion) {
        if (edicion.getId() == null) {
            throw new IllegalArgumentException("La edición no existe.");
        }
        
        //Obtenemos la edición actual en la BD para compararlas
        Edicion actual = ediciones.findById(edicion.getId()).orElseThrow(() -> new IllegalArgumentException("La edición no existe."));

        //Comprobamos que los datos introducidos son correctos
        validarEdicion(edicion, actual);

        //Si llegamos hasta aquí, la edición es correcta, la guardamos
        return ediciones.save(edicion);
    }

    private void validarCamposBasicos(Edicion edicion) {
        int anioActual = Year.now().getValue();
        int anioMax = anioActual + 100;

        //Fecha anterior o Fecha muy lejana
        if (edicion.getAnio() < anioActual || edicion.getAnio() > anioMax) {
            throw new IllegalArgumentException("El año debe estar entre " + anioActual + " y " + anioMax + ".");
        }

        //Fechas no nulas
        if (edicion.getInicioInscripcion() == null || edicion.getFinInscripcion() == null) {
            throw new IllegalArgumentException("Indica las dos fechas de inscripción.");
        }

        //No se permiten fechas de inscripción posteriores al año de la edición
        if (edicion.getInicioInscripcion().getYear() > edicion.getAnio() || edicion.getFinInscripcion().getYear() > edicion.getAnio()) {
            throw new IllegalArgumentException("Las fechas de inscripción no pueden ser posteriores al año " + edicion.getAnio() + ".");
        }

        //Fecha inicio inscripción anterior a Fecha fin inscripción
        if (edicion.getFinInscripcion().isBefore(edicion.getInicioInscripcion())) {
            throw new IllegalArgumentException("La fecha de fin es anterior a la de inicio.");
        }

        //Porcentaje correcto
        if (edicion.getPorcentajeClasificacion() < 0 || edicion.getPorcentajeClasificacion() > 100) {
            throw new IllegalArgumentException("El porcentaje debe estar entre 0 y 100.");
        }
    }

    private void validarCreacion(Edicion edicion) {
        //Primero validamos los datos comunes de la creación y edición (reglas)
        validarCamposBasicos(edicion);

        //Fechas de inscripción posteriores a la actual
        LocalDate hoy = LocalDate.now();
        if (edicion.getInicioInscripcion().isBefore(hoy) || edicion.getFinInscripcion().isBefore(hoy)) {
            throw new IllegalArgumentException("Las fechas de inscripción no pueden ser anteriores a la fecha actual.");
        }

        //Solo puede existir una edición por año
        if (ediciones.existsByAnio(edicion.getAnio())) {
            throw new IllegalArgumentException("Ya existe una edición de ese año.");
        }
    }

    private void validarEdicion(Edicion nueva, Edicion actual) {
        // Primero validamos los datos comunes de la creación y edición (reglas)
        validarCamposBasicos(nueva);

        LocalDate hoy = LocalDate.now();
        boolean inscripcionIniciada = !actual.getInicioInscripcion().isAfter(hoy);

        if (inscripcionIniciada) { // No se puede modificar el año ni la fecha de inicio si ya comenzó la inscripción
            if (nueva.getAnio() != actual.getAnio()) {
                throw new IllegalArgumentException("No se puede modificar el año una vez iniciado el plazo de inscripción.");
            }
            if (!nueva.getInicioInscripcion().equals(actual.getInicioInscripcion())) {
                throw new IllegalArgumentException("No se puede modificar la fecha de inicio una vez iniciado el plazo de inscripción.");
            }
        } else if (nueva.getInicioInscripcion().isBefore(hoy) || nueva.getFinInscripcion().isBefore(hoy)) { // Si aún no ha empezado, tampoco dejamos mover el inicio/fin a fechas pasadas
            throw new IllegalArgumentException("Las fechas de inscripción no pueden ser anteriores a la fecha actual.");
        }

        // Solo puede existir una edición por año
        if (ediciones.existsByAnioAndIdNot(nueva.getAnio(), nueva.getId())) {
            throw new IllegalArgumentException("Ya existe una edición de ese año.");
        }
    }

    private void crearEstructura(Edicion edicion) {
        for (NombreCategoria nombreCategoria : NombreCategoria.values()) {
            Categoria categoria = categorias.save(new Categoria(edicion, nombreCategoria));
            for (NombreModalidad nombreModalidad : NombreModalidad.values()) {
                Modalidad modalidad = modalidades.save(new Modalidad(categoria, nombreModalidad));
                for (NombreFase nombreFase : NombreFase.values()) {
                    fases.save(new Fase(modalidad, nombreFase));
                }
            }
        }
    }
}