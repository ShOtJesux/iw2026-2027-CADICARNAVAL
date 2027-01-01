package es.uca.iw.carnaval.agrupacion;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import es.uca.iw.carnaval.layout.MainLayout;
import jakarta.annotation.security.PermitAll;

@Route(value = "agrupacion", layout = MainLayout.class)
@PageTitle("Gestión de agrupación · Carnaval de Cádiz")
@PermitAll
public class GestionAgrupacionView extends VerticalLayout {

    public GestionAgrupacionView() {
        add(new H1("Gestión de agrupación"));
    }
}
