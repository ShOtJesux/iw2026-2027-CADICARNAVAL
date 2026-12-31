package es.uca.iw.carnaval.layout;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import com.vaadin.flow.spring.security.AuthenticationContext;
import org.springframework.security.core.userdetails.UserDetails;

@AnonymousAllowed
public class MainLayout extends AppLayout {

    public MainLayout(AuthenticationContext authenticationContext) {
        HorizontalLayout navigation = new HorizontalLayout();
        navigation.setAlignItems(Alignment.CENTER);
        navigation.add(new Anchor("/", "Inicio"));

        if (authenticationContext.getAuthenticatedUser(UserDetails.class).isPresent()) {
            navigation.add(new Span("Sesión iniciada"));
            navigation.add(new Button("Cerrar sesión", event -> authenticationContext.logout()));
        } else {
            navigation.add(new Anchor("/login", "Iniciar sesión"));
            navigation.add(new Anchor("/registro", "Registrarse"));
        }

        addToNavbar(navigation);
    }
}