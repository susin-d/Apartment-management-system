package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.service.ApartmentService;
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

@Route("admin-dashboard")
@PageTitle("Admin Dashboard")
@AnonymousAllowed
public class AdminDashboardView extends VerticalLayout {

    private final UserService userService;
    private final TenantService tenantService;
    private final ApartmentService apartmentService;
    private final MaintenanceRequestService maintenanceRequestService;
    private final ComplaintService complaintService;
    private final RentPaymentService rentPaymentService;

    public AdminDashboardView(UserService userService, TenantService tenantService,
                              ApartmentService apartmentService,
                              MaintenanceRequestService maintenanceRequestService,
                              ComplaintService complaintService, RentPaymentService rentPaymentService) {
        this.userService = userService;
        this.tenantService = tenantService;
        this.apartmentService = apartmentService;
        this.maintenanceRequestService = maintenanceRequestService;
        this.complaintService = complaintService;
        this.rentPaymentService = rentPaymentService;

        H2 title = new H2("Admin Dashboard");

        long userCount = userService.findAll().size();
        long tenantCount = tenantService.findAll().size();
        long apartmentCount = apartmentService.findAll().size();
        long requestCount = maintenanceRequestService.findAll().size();
        long complaintCount = complaintService.findAll().size();
        long overdueCount = rentPaymentService.getOverduePayments().size();

        Div usersCard = createCard("Total Users", String.valueOf(userCount));
        Div tenantsCard = createCard("Total Tenants", String.valueOf(tenantCount));
        Div apartmentsCard = createCard("Total Apartments", String.valueOf(apartmentCount));
        Div requestsCard = createCard("Maintenance Requests", String.valueOf(requestCount));
        Div complaintsCard = createCard("Complaints", String.valueOf(complaintCount));
        Div overdueCard = createCard("Overdue Payments", String.valueOf(overdueCount));

        HorizontalLayout statsLayout = new HorizontalLayout(usersCard, tenantsCard, apartmentsCard, requestsCard, complaintsCard, overdueCard);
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
        card.getStyle().set("width", "150px");

        Span titleSpan = new Span(title);
        titleSpan.getStyle().set("font-weight", "bold");
        titleSpan.getStyle().set("display", "block");

        Span valueSpan = new Span(value);
        valueSpan.getStyle().set("font-size", "24px");

        card.add(titleSpan, valueSpan);
        return card;
    }
}