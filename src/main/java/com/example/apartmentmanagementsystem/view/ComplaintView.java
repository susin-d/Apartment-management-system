package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.Complaint;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.service.ComplaintService;
import com.example.apartmentmanagementsystem.service.TenantService;
import com.example.apartmentmanagementsystem.service.UserService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Route("complaints")
@PageTitle("Complaints")
@AnonymousAllowed
public class ComplaintView extends VerticalLayout {

    private final UserService userService;
    private final TenantService tenantService;
    private final ComplaintService complaintService;

    private Grid<Complaint> grid;
    private Binder<Complaint> binder;

    public ComplaintView(UserService userService, TenantService tenantService,
                         ComplaintService complaintService) {
        this.userService = userService;
        this.tenantService = tenantService;
        this.complaintService = complaintService;

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        Tenant tenant = tenantService.findByUser(user).orElseThrow(() -> new RuntimeException("Tenant not found"));

        H2 title = new H2("Complaints");

        grid = new Grid<>(Complaint.class, false);
        grid.addColumn(Complaint::getDescription).setHeader("Description");
        grid.addColumn(complaint -> complaint.getStatus().toString()).setHeader("Status");
        grid.addColumn(Complaint::getCreatedDate).setHeader("Created Date");

        grid.setItems(complaintService.findByTenant(tenant));

        Button addButton = new Button("Add Complaint", event -> openAddDialog(tenant));

        add(title, addButton, grid);
        setSizeFull();
    }

    private void openAddDialog(Tenant tenant) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("New Complaint");

        Complaint complaint = new Complaint();
        complaint.setTenant(tenant);

        binder = new Binder<>(Complaint.class);
        binder.setBean(complaint);

        TextArea description = new TextArea("Description");
        binder.forField(description).asRequired().bind(Complaint::getDescription, Complaint::setDescription);

        Button saveButton = new Button("Save", event -> {
            if (binder.validate().isOk()) {
                try {
                    complaintService.save(complaint);
                    grid.setItems(complaintService.findByTenant(tenant));
                    dialog.close();
                    Notification.show("Complaint submitted", 3000, Notification.Position.MIDDLE);
                } catch (Exception e) {
                    Notification.show("Error: " + e.getMessage(), 3000, Notification.Position.MIDDLE);
                }
            }
        });

        Button cancelButton = new Button("Cancel", event -> dialog.close());

        dialog.add(description, saveButton, cancelButton);
        dialog.open();
    }
}