package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.Role;
import com.example.apartmentmanagementsystem.service.UiService;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HighlightConditions;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.theme.lumo.LumoUtility;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

public class MainLayout extends AppLayout {

    private final UiService uiService;

    private RouterLink loginLink;
    private RouterLink registrationLink;
    private RouterLink profileLink;
    private RouterLink tenantDashboardLink;
    private RouterLink maintenanceRequestLink;
    private RouterLink complaintLink;
    private RouterLink paymentHistoryLink;
    private RouterLink adminDashboardLink;
    private RouterLink manageTenantsLink;
    private RouterLink manageApartmentsLink;
    private RouterLink viewAllRequestsLink;
    private RouterLink reportsLink;

    public MainLayout(UiService uiService) {
        this.uiService = uiService;
        createHeader();
        createDrawer();
    }

    public MainLayout() {
        createHeader();
        createDrawer();
    }

    private void createHeader() {
        H1 logo = new H1("Apartment Management System");
        logo.addClassNames(
            LumoUtility.FontSize.LARGE,
            LumoUtility.Margin.MEDIUM);

        var header = new HorizontalLayout(new DrawerToggle(), logo);

        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.expand(logo);
        header.setWidthFull();
        header.addClassNames(
            LumoUtility.Padding.Vertical.NONE,
            LumoUtility.Padding.Horizontal.MEDIUM);

        addToNavbar(header);
    }

    private void createDrawer() {
        loginLink = new RouterLink("Login", LoginView.class);
        loginLink.setHighlightCondition(HighlightConditions.sameLocation());

        registrationLink = new RouterLink("Registration", RegistrationView.class);
        registrationLink.setHighlightCondition(HighlightConditions.sameLocation());

        profileLink = new RouterLink("Profile", ProfileView.class);
        profileLink.setHighlightCondition(HighlightConditions.sameLocation());

        tenantDashboardLink = new RouterLink("Tenant Dashboard", TenantDashboardView.class);
        tenantDashboardLink.setHighlightCondition(HighlightConditions.sameLocation());

        maintenanceRequestLink = new RouterLink("Maintenance Requests", MaintenanceRequestView.class);
        maintenanceRequestLink.setHighlightCondition(HighlightConditions.sameLocation());

        complaintLink = new RouterLink("Complaints", ComplaintView.class);
        complaintLink.setHighlightCondition(HighlightConditions.sameLocation());

        paymentHistoryLink = new RouterLink("Payment History", PaymentHistoryView.class);
        paymentHistoryLink.setHighlightCondition(HighlightConditions.sameLocation());

        adminDashboardLink = new RouterLink("Admin Dashboard", AdminDashboardView.class);
        adminDashboardLink.setHighlightCondition(HighlightConditions.sameLocation());

        manageTenantsLink = new RouterLink("Manage Tenants", ManageTenantsView.class);
        manageTenantsLink.setHighlightCondition(HighlightConditions.sameLocation());

        manageApartmentsLink = new RouterLink("Manage Apartments", ManageApartmentsView.class);
        manageApartmentsLink.setHighlightCondition(HighlightConditions.sameLocation());

        viewAllRequestsLink = new RouterLink("View All Requests", ViewAllRequestsView.class);
        viewAllRequestsLink.setHighlightCondition(HighlightConditions.sameLocation());

        reportsLink = new RouterLink("Reports", ReportsView.class);
        reportsLink.setHighlightCondition(HighlightConditions.sameLocation());

        updateNavigationVisibility();

        addToDrawer(new VerticalLayout(
            loginLink,
            registrationLink,
            profileLink,
            tenantDashboardLink,
            maintenanceRequestLink,
            complaintLink,
            paymentHistoryLink,
            adminDashboardLink,
            manageTenantsLink,
            manageApartmentsLink,
            viewAllRequestsLink,
            reportsLink
        ));
    }

    private void updateNavigationVisibility() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getName())) {
            // Not authenticated
            loginLink.setVisible(true);
            registrationLink.setVisible(true);
            profileLink.setVisible(false);
            tenantDashboardLink.setVisible(false);
            maintenanceRequestLink.setVisible(false);
            complaintLink.setVisible(false);
            paymentHistoryLink.setVisible(false);
            adminDashboardLink.setVisible(false);
            manageTenantsLink.setVisible(false);
            manageApartmentsLink.setVisible(false);
            viewAllRequestsLink.setVisible(false);
            reportsLink.setVisible(false);
        } else {
            // Authenticated
            loginLink.setVisible(false);
            registrationLink.setVisible(false);
            profileLink.setVisible(true);

            boolean isTenant = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_TENANT"));
            boolean isManager = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_MANAGER"));
            boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

            tenantDashboardLink.setVisible(isTenant);
            maintenanceRequestLink.setVisible(isTenant);
            complaintLink.setVisible(isTenant);
            paymentHistoryLink.setVisible(isTenant);

            adminDashboardLink.setVisible(isAdmin);
            manageTenantsLink.setVisible(isAdmin || isManager);
            manageApartmentsLink.setVisible(isAdmin || isManager);
            viewAllRequestsLink.setVisible(isAdmin || isManager);
            reportsLink.setVisible(isAdmin || isManager);
        }
    }

    @Override
    protected void onAttach(com.vaadin.flow.component.AttachEvent attachEvent) {
        super.onAttach(attachEvent);
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getName())) {
            uiService.registerUi(auth.getName(), attachEvent.getUI());
        }
    }
}