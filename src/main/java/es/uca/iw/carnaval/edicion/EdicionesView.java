package es.uca.iw.carnaval.edicion;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.renderer.LocalDateRenderer;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import es.uca.iw.carnaval.layout.MainLayout;
import jakarta.annotation.security.RolesAllowed;

@Route(value = "admin/ediciones", layout = MainLayout.class)
@PageTitle("Ediciones")
@RolesAllowed("ADMINISTRADOR")
public class EdicionesView extends VerticalLayout {

    private final EdicionService servicio;
    private final Grid<Edicion> tabla = new Grid<>(Edicion.class, false);
    private final Binder<Edicion> binder = new Binder<>();
    private Edicion actual;

    public EdicionesView(EdicionService servicio) {
        this.servicio = servicio;

        //La tabla mostrada
        tabla.addColumn(Edicion::getAnio).setHeader("Año");
        tabla.addColumn(new LocalDateRenderer<>(Edicion::getInicioInscripcion, "dd/MM/yyyy")).setHeader("Inicio inscripción");
        tabla.addColumn(new LocalDateRenderer<>(Edicion::getFinInscripcion, "dd/MM/yyyy")).setHeader("Fin inscripción");
        tabla.addColumn(Edicion::getPorcentajeClasificacion).setHeader("% clasificación");
        tabla.setItems(servicio.listar());

        IntegerField anio = new IntegerField("Año");
        DatePicker inicio = new DatePicker("Inicio inscripción");
        DatePicker fin = new DatePicker("Fin inscripción");
        NumberField porcentaje = new NumberField("% clasificación");

        //Campos para escribir
        binder.forField(anio).asRequired("Obligatorio").bind(Edicion::getAnio, Edicion::setAnio);
        binder.forField(inicio).asRequired("Obligatorio").bind(Edicion::getInicioInscripcion, Edicion::setInicioInscripcion);
        binder.forField(fin).asRequired("Obligatorio").bind(Edicion::getFinInscripcion, Edicion::setFinInscripcion);
        binder.forField(porcentaje).asRequired("Obligatorio").bind(Edicion::getPorcentajeClasificacion, Edicion::setPorcentajeClasificacion);

        tabla.asSingleSelect().addValueChangeListener(e -> {
            actual = e.getValue();
            binder.readBean(actual);
        });

        Button guardar = new Button("Guardar", e -> guardar());
        Button nueva = new Button("Nueva", e -> limpiar());

        add(new H1("Ediciones"), tabla, new FormLayout(anio, inicio, fin, porcentaje), guardar, nueva);
    }

    private void guardar() {
        //Si hay una fila seleccionada, usa esa edición, sino crea una vacia
        Edicion edicion = actual != null ? actual : new Edicion();

        //Copia las casillas a la edición
        if (!binder.writeBeanIfValid(edicion)) {
            return;
        }
        try {
            //Si era nueva se llama a crear sino a editar
            if (actual == null) {
                servicio.crear(edicion);
            } else {
                servicio.editar(edicion);
            }

            //Vuelve a mostrar la tabla actualizada
            tabla.setItems(servicio.listar());

            //Limpia los campos
            limpiar();
            Notification.show("Edición guardada");
        } catch (IllegalArgumentException ex) {
            Notification.show(ex.getMessage());
        }
    }

    private void limpiar() {
        tabla.deselectAll();
        actual = null;
        binder.readBean(null);
    }
}