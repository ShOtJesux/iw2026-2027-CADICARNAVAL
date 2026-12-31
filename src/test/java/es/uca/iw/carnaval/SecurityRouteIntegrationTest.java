package es.uca.iw.carnaval;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.vaadin.browserless.SpringBrowserlessTest;
import com.vaadin.flow.component.login.LoginForm;
import es.uca.iw.carnaval.admin.AdminEdicionesView;
import es.uca.iw.carnaval.agrupacion.GestionAgrupacionView;
import es.uca.iw.carnaval.home.HomeView;
import es.uca.iw.carnaval.registro.RegistroView;
import es.uca.iw.carnaval.seguridad.LoginView;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;

@SpringBootTest
class SecurityRouteIntegrationTest extends SpringBrowserlessTest {

    @Test
    void homeLoginYRegistroSonAccesiblesSinSesion() {
        assertInstanceOf(HomeView.class, navigate(HomeView.class));
        assertInstanceOf(LoginView.class, navigate(LoginView.class));
        assertInstanceOf(RegistroView.class, navigate(RegistroView.class));

        navigate("login?error", LoginView.class);
        assertTrue(find(LoginForm.class).single().isError());
    }

    @Test
    void unaSesionEsNecesariaParaLasRutasProtegidas() {
        assertThrows(IllegalArgumentException.class, () -> navigate(AdminEdicionesView.class));
        assertInstanceOf(LoginView.class, getCurrentView());

        navigate(HomeView.class);
        assertThrows(IllegalArgumentException.class, () -> navigate(GestionAgrupacionView.class));
        assertInstanceOf(LoginView.class, getCurrentView());
    }

    @Test
    @WithMockUser(roles = "USUARIO")
    void usuarioPuedeGestionarAgrupacionPeroNoEdiciones() {
        assertInstanceOf(GestionAgrupacionView.class, navigate(GestionAgrupacionView.class));

        assertThrows(IllegalArgumentException.class, () -> navigate(AdminEdicionesView.class));

        assertNotEquals(AdminEdicionesView.class, getCurrentView().getClass());
    }

    @Test
    @WithMockUser(roles = "ADMINISTRADOR")
    void administradorPuedeGestionarEdiciones() {
        assertInstanceOf(AdminEdicionesView.class, navigate(AdminEdicionesView.class));
    }
}