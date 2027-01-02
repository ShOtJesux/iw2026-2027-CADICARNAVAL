package es.uca.iw.carnaval.sorteo;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.router.Route;
import es.uca.iw.carnaval.edicion.Edicion;
import es.uca.iw.carnaval.edicion.EdicionService;
import es.uca.iw.carnaval.edicion.NombreCategoria;
import es.uca.iw.carnaval.edicion.NombreFase;
import es.uca.iw.carnaval.layout.MainLayout;
import jakarta.annotation.security.RolesAllowed;
import com.vaadin.flow.component.html.Paragraph;
import java.time.format.DateTimeFormatter;

@Route(value = "admin/sesiones", layout = MainLayout.class)
@RolesAllowed("ADMINISTRADOR")
public class SesionesView extends VerticalLayout {

    private final SesionService servicio;
    private final Select<Edicion> edicion = new Select<>();
    private final Select<NombreCategoria> categoria = new Select<>();
    private final Select<NombreFase> fase = new Select<>();
    private final Grid<Sesion> tabla = new Grid<>();

    public SesionesView(SesionService servicio, EdicionService ediciones) {
        this.servicio = servicio;

        edicion.setLabel("Edición");
        edicion.setItems(ediciones.listar());
        edicion.setItemLabelGenerator(e -> String.valueOf(e.getAnio()));
        categoria.setLabel("Categoría");
        categoria.setItems(NombreCategoria.values());
        fase.setLabel("Fase");
        fase.setItems(NombreFase.values());

        //Cuando cambia algo se refresca
        edicion.addValueChangeListener(e -> refrescar());
        categoria.addValueChangeListener(e -> refrescar());
        fase.addValueChangeListener(e -> refrescar());

        DateTimePicker fechaHora = new DateTimePicker("Fecha y hora");
        Button anadir = new Button("Añadir sesión", e -> {

            //si falta edición, categoría o fase devuelve un error
            if (edicion.isEmpty() || categoria.isEmpty() || fase.isEmpty()) {
                Notification.show("Elige edición, categoría y fase.");
                return;
            }

            //Añadimos la sesion indicada y refrescamos la pantalla
            try {
                servicio.anadirSesion(edicion.getValue().getId(), categoria.getValue(), fase.getValue(), fechaHora.getValue());
                refrescar();
                Notification.show("Sesión añadida");
            } catch (IllegalArgumentException ex) {
                Notification.show(ex.getMessage());
            }
        });

        //Tabla de muestreo
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        tabla.addColumn(sesion -> sesion.getFechaHora().format(formato)).setHeader("Fecha y hora");

        add(new H1("Sesiones"),new Paragraph("Cada sesión incluye comparsas, coros, chirigotas y cuartetos."),edicion, categoria, fase, fechaHora, anadir, tabla);
    }

    private void refrescar() {
        if (!edicion.isEmpty() && !categoria.isEmpty() && !fase.isEmpty()) {
            tabla.setItems(servicio.listarSesiones(edicion.getValue().getId(), categoria.getValue(), fase.getValue()));
        }
    }
}