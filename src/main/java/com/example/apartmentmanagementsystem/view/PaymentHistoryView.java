package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.RentPayment;
import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.service.RentPaymentService;
import com.example.apartmentmanagementsystem.service.TenantService;
import com.example.apartmentmanagementsystem.service.UserService;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Route("payment-history")
@PageTitle("Payment History")
@AnonymousAllowed
public class PaymentHistoryView extends VerticalLayout {

    private final UserService userService;
    private final TenantService tenantService;
    private final RentPaymentService rentPaymentService;

    public PaymentHistoryView(UserService userService, TenantService tenantService,
                              RentPaymentService rentPaymentService) {
        this.userService = userService;
        this.tenantService = tenantService;
        this.rentPaymentService = rentPaymentService;

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        Tenant tenant = tenantService.findByUser(user).orElseThrow(() -> new RuntimeException("Tenant not found"));

        H2 title = new H2("Payment History");

        Grid<RentPayment> grid = new Grid<>(RentPayment.class, false);
        grid.addColumn(payment -> payment.getAmount().toString()).setHeader("Amount");
        grid.addColumn(RentPayment::getPaymentDate).setHeader("Payment Date");
        grid.addColumn(RentPayment::getDueDate).setHeader("Due Date");
        grid.addColumn(payment -> payment.getStatus().toString()).setHeader("Status");

        grid.setItems(rentPaymentService.findByTenant(tenant));

        add(title, grid);
        setSizeFull();
    }
}