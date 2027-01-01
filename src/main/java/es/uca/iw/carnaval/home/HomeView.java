package es.uca.iw.carnaval.home;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import es.uca.iw.carnaval.layout.MainLayout;

@Route(value = "", layout = MainLayout.class)
@PageTitle("Inicio · Carnaval de Cádiz")
@AnonymousAllowed
public class HomeView extends VerticalLayout {

    public HomeView() {
        add(new H1("Carnaval de Cádiz"),
            new Paragraph("Concurso de agrupaciones y memoria histórica del Carnaval."));
    }
}