package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.service.TenantService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route("manage-tenants")
@PageTitle("Manage Tenants")
@AnonymousAllowed
public class ManageTenantsView extends VerticalLayout {

    private final TenantService tenantService;

    private Grid<Tenant> grid;

    public ManageTenantsView(TenantService tenantService) {
        this.tenantService = tenantService;

        H2 title = new H2("Manage Tenants");

        grid = new Grid<>(Tenant.class, false);
        grid.addColumn(tenant -> tenant.getUser().getUsername()).setHeader("Username");
        grid.addColumn(tenant -> tenant.getApartment().getAddress()).setHeader("Apartment");
        grid.addColumn(Tenant::getLeaseStartDate).setHeader("Lease Start");
        grid.addColumn(Tenant::getLeaseEndDate).setHeader("Lease End");

        grid.setItems(tenantService.findAll());

        Button addButton = new Button("Add Tenant", event -> {
            // Add dialog for new tenant
        });

        Button editButton = new Button("Edit", event -> {
            // Edit selected
        });

        Button deleteButton = new Button("Delete", event -> {
            Tenant selected = grid.asSingleSelect().getValue();
            if (selected != null) {
                tenantService.deleteById(selected.getId());
                grid.setItems(tenantService.findAll());
            }
        });

        add(title, addButton, editButton, deleteButton, grid);
        setSizeFull();
    }
}