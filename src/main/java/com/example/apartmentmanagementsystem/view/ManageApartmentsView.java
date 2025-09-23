package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.Apartment;
import com.example.apartmentmanagementsystem.service.ApartmentService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route("manage-apartments")
@PageTitle("Manage Apartments")
@AnonymousAllowed
public class ManageApartmentsView extends VerticalLayout {

    private final ApartmentService apartmentService;

    private Grid<Apartment> grid;

    public ManageApartmentsView(ApartmentService apartmentService) {
        this.apartmentService = apartmentService;

        H2 title = new H2("Manage Apartments");

        grid = new Grid<>(Apartment.class, false);
        grid.addColumn(Apartment::getAddress).setHeader("Address");
        grid.addColumn(Apartment::getApartmentNumber).setHeader("Number");
        grid.addColumn(Apartment::getSize).setHeader("Size");
        grid.addColumn(apartment -> apartment.getRentAmount().toString()).setHeader("Rent");

        grid.setItems(apartmentService.findAll());

        Button addButton = new Button("Add Apartment", event -> {
            // Add dialog
        });

        Button editButton = new Button("Edit", event -> {
            // Edit selected
        });

        Button deleteButton = new Button("Delete", event -> {
            Apartment selected = grid.asSingleSelect().getValue();
            if (selected != null) {
                apartmentService.deleteById(selected.getId());
                grid.setItems(apartmentService.findAll());
            }
        });

        add(title, addButton, editButton, deleteButton, grid);
        setSizeFull();
    }
}