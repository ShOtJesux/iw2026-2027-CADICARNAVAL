package es.uca.iw.carnaval.admin;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import es.uca.iw.carnaval.layout.MainLayout;
import jakarta.annotation.security.RolesAllowed;

@Route(value = "admin/ediciones", layout = MainLayout.class)
@PageTitle("Gestión de ediciones · Carnaval de Cádiz")
@RolesAllowed("ADMINISTRADOR")
public class AdminEdicionesView extends VerticalLayout {

    public AdminEdicionesView() {
        add(new H1("Gestión de ediciones"));
    }
}
