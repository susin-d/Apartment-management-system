package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.MaintenanceRequest;
import com.example.apartmentmanagementsystem.entity.Priority;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.service.MaintenanceRequestService;
import com.example.apartmentmanagementsystem.service.TenantService;
import com.example.apartmentmanagementsystem.service.UserService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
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

@Route("maintenance-requests")
@PageTitle("Maintenance Requests")
@AnonymousAllowed
public class MaintenanceRequestView extends VerticalLayout {

    private final UserService userService;
    private final TenantService tenantService;
    private final MaintenanceRequestService maintenanceRequestService;

    private Grid<MaintenanceRequest> grid;
    private Binder<MaintenanceRequest> binder;

    public MaintenanceRequestView(UserService userService, TenantService tenantService,
                                  MaintenanceRequestService maintenanceRequestService) {
        this.userService = userService;
        this.tenantService = tenantService;
        this.maintenanceRequestService = maintenanceRequestService;

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        Tenant tenant = tenantService.findByUser(user).orElseThrow(() -> new RuntimeException("Tenant not found"));

        H2 title = new H2("Maintenance Requests");

        grid = new Grid<>(MaintenanceRequest.class, false);
        grid.addColumn(MaintenanceRequest::getDescription).setHeader("Description");
        grid.addColumn(request -> request.getPriority().toString()).setHeader("Priority");
        grid.addColumn(request -> request.getStatus().toString()).setHeader("Status");
        grid.addColumn(MaintenanceRequest::getCreatedDate).setHeader("Created Date");

        grid.setItems(maintenanceRequestService.findByTenant(tenant));

        Button addButton = new Button("Add Request", event -> openAddDialog(tenant));

        add(title, addButton, grid);
        setSizeFull();
    }

    private void openAddDialog(Tenant tenant) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("New Maintenance Request");

        MaintenanceRequest request = new MaintenanceRequest();
        request.setTenant(tenant);

        binder = new Binder<>(MaintenanceRequest.class);
        binder.setBean(request);

        TextArea description = new TextArea("Description");
        binder.forField(description).asRequired().bind(MaintenanceRequest::getDescription, MaintenanceRequest::setDescription);

        ComboBox<Priority> priority = new ComboBox<>("Priority");
        priority.setItems(Priority.values());
        binder.forField(priority).asRequired().bind(MaintenanceRequest::getPriority, MaintenanceRequest::setPriority);

        Button saveButton = new Button("Save", event -> {
            if (binder.validate().isOk()) {
                try {
                    maintenanceRequestService.save(request);
                    grid.setItems(maintenanceRequestService.findByTenant(tenant));
                    dialog.close();
                    Notification.show("Request submitted", 3000, Notification.Position.MIDDLE);
                } catch (Exception e) {
                    Notification.show("Error: " + e.getMessage(), 3000, Notification.Position.MIDDLE);
                }
            }
        });

        Button cancelButton = new Button("Cancel", event -> dialog.close());

        dialog.add(description, priority, saveButton, cancelButton);
        dialog.open();
    }
}