package es.uca.iw.carnaval.sorteo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.vaadin.browserless.SpringBrowserlessTest;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;

@SpringBootTest
class SesionesViewTest extends SpringBrowserlessTest {

    @Test
    @WithMockUser(roles = "ADMINISTRADOR")
    void sinElegirNadaNoSeAnadeLaSesion() {
        navigate(SesionesView.class);

        find(Button.class).withText("Añadir sesión").single().click();

        assertEquals(0, find(Grid.class).single().getListDataView().getItemCount());
    }

    @Test
    @WithMockUser(roles = "USUARIO")
    void unUsuarioNormalNoPuedeEntrar() {
        assertThrows(IllegalArgumentException.class, () -> navigate(SesionesView.class));
    }
}