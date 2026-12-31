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
        validar(edicion);

        //Solo puede existir una edición por año
        if (ediciones.existsByAnio(edicion.getAnio())) {
            throw new IllegalArgumentException("Ya existe una edición de ese año.");
        }

        //Si llegamos hasta aquí, la edición es correcta, la guardamos
        Edicion guardada = ediciones.save(edicion);
        crearEstructura(guardada);
        return guardada;
    }

    @Transactional
    public Edicion editar(Edicion edicion) {
        //Comprobamos que los datos introducidos son correctos
        validar(edicion);

        //Solo puede existir una edición por año
        if (ediciones.existsByAnioAndIdNot(edicion.getAnio(), edicion.getId())) {
            throw new IllegalArgumentException("Ya existe una edición de ese año.");
        }

        //Si llegamos hasta aquí, la edición es correcta, la guardamos
        return ediciones.save(edicion);
    }

    private void validar(Edicion edicion) {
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

        //Fechas de inscripción posteriores a la actual
        LocalDate hoy = LocalDate.now();
        if (edicion.getInicioInscripcion().isBefore(hoy) || edicion.getFinInscripcion().isBefore(hoy)) {
            throw new IllegalArgumentException("Las fechas de inscripción no pueden ser anteriores a la fecha actual.");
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