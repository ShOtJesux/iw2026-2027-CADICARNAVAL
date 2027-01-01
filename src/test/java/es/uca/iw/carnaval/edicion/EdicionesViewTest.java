package es.uca.iw.carnaval.edicion;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.vaadin.browserless.SpringBrowserlessTest;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
@WithMockUser(roles = "ADMINISTRADOR")
class EdicionesViewTest extends SpringBrowserlessTest {

    @Test
    void creaDesdeFormulario() {
        navigate(EdicionesView.class);
        Grid<?> tabla = find(Grid.class).single();
        int antes = tabla.getListDataView().getItemCount();

        //Rellenar el formulario
        find(IntegerField.class).withLabel("Año").single().setValue(2060);
        find(DatePicker.class).withLabel("Inicio inscripción").single().setValue(LocalDate.of(2060, 1, 10));
        find(DatePicker.class).withLabel("Fin inscripción").single().setValue(LocalDate.of(2060, 1, 31));
        find(NumberField.class).withLabel("% clasificación").single().setValue(40.0);

        //Pulsar Guardar
        find(Button.class).withText("Guardar").single().click();

        assertEquals(antes + 1, tabla.getListDataView().getItemCount());
    }

    @Test
    void noCrearConFechasErroneas() {
        navigate(EdicionesView.class);
        Grid<?> tabla = find(Grid.class).single();
        int antes = tabla.getListDataView().getItemCount();

        IntegerField anio = find(IntegerField.class).withLabel("Año").single();
        DatePicker inicio = find(DatePicker.class).withLabel("Inicio inscripción").single();
        DatePicker fin = find(DatePicker.class).withLabel("Fin inscripción").single();
        NumberField porcentaje = find(NumberField.class).withLabel("% clasificación").single();

        anio.setValue(2027);
        inicio.setValue(LocalDate.of(2027, 1, 20));
        fin.setValue(LocalDate.of(2027, 1, 10));
        porcentaje.setValue(80.0);

        find(Button.class).withText("Guardar").single().click();

        assertEquals(antes, tabla.getListDataView().getItemCount());
        assertEquals(2027, anio.getValue());
    }
}