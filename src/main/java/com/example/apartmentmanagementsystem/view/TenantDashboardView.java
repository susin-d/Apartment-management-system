package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.Tenant;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.service.ComplaintService;
import com.example.apartmentmanagementsystem.service.MaintenanceRequestService;
import com.example.apartmentmanagementsystem.service.RentPaymentService;
import com.example.apartmentmanagementsystem.service.TenantService;
import com.example.apartmentmanagementsystem.service.UserService;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Route("tenant-dashboard")
@PageTitle("Tenant Dashboard")
@AnonymousAllowed
public class TenantDashboardView extends VerticalLayout {

    private final UserService userService;
    private final TenantService tenantService;
    private final MaintenanceRequestService maintenanceRequestService;
    private final ComplaintService complaintService;
    private final RentPaymentService rentPaymentService;

    public TenantDashboardView(UserService userService, TenantService tenantService,
                               MaintenanceRequestService maintenanceRequestService,
                               ComplaintService complaintService, RentPaymentService rentPaymentService) {
        this.userService = userService;
        this.tenantService = tenantService;
        this.maintenanceRequestService = maintenanceRequestService;
        this.complaintService = complaintService;
        this.rentPaymentService = rentPaymentService;

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));
        Tenant tenant = tenantService.findByUser(user).orElseThrow(() -> new RuntimeException("Tenant not found"));

        H2 title = new H2("Tenant Dashboard");

        long requestCount = maintenanceRequestService.findByTenant(tenant).size();
        long complaintCount = complaintService.findByTenant(tenant).size();
        long paymentCount = rentPaymentService.findByTenant(tenant).size();

        Div requestsCard = createCard("Maintenance Requests", String.valueOf(requestCount));
        Div complaintsCard = createCard("Complaints", String.valueOf(complaintCount));
        Div paymentsCard = createCard("Payments", String.valueOf(paymentCount));

        HorizontalLayout statsLayout = new HorizontalLayout(requestsCard, complaintsCard, paymentsCard);
        statsLayout.setSpacing(true);

        add(title, statsLayout);
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setSizeFull();
    }

    private Div createCard(String title, String value) {
        Div card = new Div();
        card.getStyle().set("border", "1px solid #ccc");
        card.getStyle().set("border-radius", "8px");
        card.getStyle().set("padding", "16px");
        card.getStyle().set("text-align", "center");
        card.getStyle().set("width", "200px");

        Span titleSpan = new Span(title);
        titleSpan.getStyle().set("font-weight", "bold");
        titleSpan.getStyle().set("display", "block");

        Span valueSpan = new Span(value);
        valueSpan.getStyle().set("font-size", "24px");

        card.add(titleSpan, valueSpan);
        return card;
    }
}