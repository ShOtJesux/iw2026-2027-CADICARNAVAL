package es.uca.iw.carnaval.registro;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import es.uca.iw.carnaval.layout.MainLayout;
import es.uca.iw.carnaval.usuario.Usuario;

@Route(value = "registro", layout = MainLayout.class)
@PageTitle("Registro · Carnaval de Cádiz")
@AnonymousAllowed
public class RegistroView extends VerticalLayout {

    private final RegistroService registroService;
    private final EmailField correo = new EmailField("Correo electrónico");
    private final PasswordField contrasena = new PasswordField("Contraseña");
    private final PasswordField confirmarContrasena = new PasswordField("Confirmar contraseña");
    private final Paragraph mensaje = new Paragraph();
    private final Div avisoExito = new Div();
    private final Span textoExito = new Span();

    public RegistroView(RegistroService registroService) {
        this.registroService = registroService;

        correo.setRequiredIndicatorVisible(true);
        correo.setErrorMessage("Introduce un correo electrónico válido.");
        correo.setWidthFull();
        contrasena.setRequiredIndicatorVisible(true);
        contrasena.setMinLength(8);
        contrasena.setErrorMessage("La contraseña debe tener al menos 8 caracteres.");
        contrasena.setWidthFull();
        confirmarContrasena.setRequiredIndicatorVisible(true);
        confirmarContrasena.setWidthFull();

        Anchor enlaceLogin = new Anchor("/login", "Iniciar sesión");
        enlaceLogin.getStyle().set("font-weight", "600").set("color", "#14532d");
        avisoExito.add(textoExito, new Span(" "), enlaceLogin);
        avisoExito.getStyle()
            .set("background-color", "#dcfce7")
            .set("border", "1px solid #86efac")
            .set("color", "#14532d")
            .set("padding", "0.75rem 1rem")
            .set("border-radius", "0.5rem")
            .set("width", "100%")
            .set("box-sizing", "border-box");
        avisoExito.setVisible(false);

        Button registrarse = new Button("Registrarse", event -> registrar());
        add(new H1("Registro de usuario"), avisoExito, correo, contrasena, confirmarContrasena, registrarse, mensaje);
        setMaxWidth("32rem");
        setMargin(true);
    }

    private void registrar() {
        mensaje.setText("");
        avisoExito.setVisible(false);
        correo.setInvalid(false);
        contrasena.setInvalid(false);
        confirmarContrasena.setInvalid(false);

        if (contrasena.getValue() == null || contrasena.getValue().length() < 8) {
            contrasena.setInvalid(true);
            mensaje.setText("La contraseña debe tener al menos 8 caracteres.");
            return;
        }
        if (!contrasena.getValue().equals(confirmarContrasena.getValue())) {
            confirmarContrasena.setInvalid(true);
            mensaje.setText("Las contraseñas no coinciden.");
            return;
        }

        try {
            Usuario usuario = registroService.registrarUsuario(correo.getValue(), contrasena.getValue());
            textoExito.setText("Registro completado correctamente para " + usuario.getCorreo() + ".");
            avisoExito.setVisible(true);
            correo.clear();
            contrasena.clear();
            confirmarContrasena.clear();
            correo.setInvalid(false);
            contrasena.setInvalid(false);
            confirmarContrasena.setInvalid(false);
        } catch (IllegalArgumentException exception) {
            if (exception.getMessage().startsWith("Introduce un correo")) {
                correo.setInvalid(true);
            }
            mensaje.setText(exception.getMessage());
        }
    }
}