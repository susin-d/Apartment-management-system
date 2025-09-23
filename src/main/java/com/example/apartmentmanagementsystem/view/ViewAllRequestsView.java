package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.MaintenanceRequest;
import com.example.apartmentmanagementsystem.service.MaintenanceRequestService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route("view-all-requests")
@PageTitle("View All Requests")
@AnonymousAllowed
public class ViewAllRequestsView extends VerticalLayout {

    private final MaintenanceRequestService maintenanceRequestService;

    private Grid<MaintenanceRequest> grid;

    public ViewAllRequestsView(MaintenanceRequestService maintenanceRequestService) {
        this.maintenanceRequestService = maintenanceRequestService;

        H2 title = new H2("All Maintenance Requests");

        TextField filter = new TextField("Filter by description");
        filter.setValueChangeMode(ValueChangeMode.EAGER);
        filter.addValueChangeListener(e -> updateList(e.getValue()));

        grid = new Grid<>(MaintenanceRequest.class, false);
        grid.addColumn(request -> request.getTenant().getUser().getUsername()).setHeader("Tenant");
        grid.addColumn(MaintenanceRequest::getDescription).setHeader("Description");
        grid.addColumn(request -> request.getPriority().toString()).setHeader("Priority");
        grid.addColumn(request -> request.getStatus().toString()).setHeader("Status");

        updateList("");

        add(title, filter, grid);
        setSizeFull();
    }

    private void updateList(String filterText) {
        grid.setItems(maintenanceRequestService.findAll().stream()
            .filter(request -> request.getDescription().toLowerCase().contains(filterText.toLowerCase())));
    }
}