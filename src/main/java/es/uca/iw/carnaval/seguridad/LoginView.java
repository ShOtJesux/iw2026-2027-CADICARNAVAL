package es.uca.iw.carnaval.seguridad;

import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.login.LoginI18n;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route("login")
@PageTitle("Iniciar sesión · Carnaval de Cádiz")
@AnonymousAllowed
public class LoginView extends VerticalLayout implements BeforeEnterObserver {

    private final LoginForm loginForm = new LoginForm();

    public LoginView() {
        LoginI18n i18n = crearI18nEspanol();
        loginForm.setI18n(i18n);
        loginForm.setAction("login");

        add(new H1("Iniciar sesión"), loginForm,
            new Anchor("registro", "Crear una cuenta"));
        setMaxWidth("32rem");
        setMargin(true);
    }

    static LoginI18n crearI18nEspanol() {
        LoginI18n i18n = new LoginI18n();
        LoginI18n.Header header = new LoginI18n.Header();
        header.setTitle("Iniciar sesión");
        header.setDescription("Accede con tu correo electrónico y contraseña.");
        i18n.setHeader(header);

        LoginI18n.Form form = new LoginI18n.Form();
        form.setTitle("Iniciar sesión");
        form.setUsername("Correo electrónico");
        form.setPassword("Contraseña");
        form.setSubmit("Iniciar sesión");
        form.setForgotPassword("");
        i18n.setForm(form);

        LoginI18n.ErrorMessage errorMessage = new LoginI18n.ErrorMessage();
        errorMessage.setTitle("Error de inicio de sesión");
        errorMessage.setMessage("Correo o contraseña incorrectos");
        i18n.setErrorMessage(errorMessage);
        i18n.setAdditionalInformation("");
        return i18n;
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        loginForm.setError(event.getLocation().getQueryParameters()
            .getParameters().containsKey("error"));
    }
}
