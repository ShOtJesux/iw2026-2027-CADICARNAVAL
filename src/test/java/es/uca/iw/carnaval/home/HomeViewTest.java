package es.uca.iw.carnaval.home;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.vaadin.browserless.SpringBrowserlessTest;
import com.vaadin.flow.component.html.H1;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class HomeViewTest extends SpringBrowserlessTest {

    @Test
    void muestraTituloConcurso() {
        navigate(HomeView.class);

        H1 titulo = find(H1.class).single();

        assertEquals("Carnaval de Cádiz", titulo.getText());
    }
}