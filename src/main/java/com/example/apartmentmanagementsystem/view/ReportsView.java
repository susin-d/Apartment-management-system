package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.service.RentPaymentService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;

@Route("reports")
@PageTitle("Reports")
@AnonymousAllowed
public class ReportsView extends VerticalLayout {

    private final RentPaymentService rentPaymentService;

    public ReportsView(RentPaymentService rentPaymentService) {
        this.rentPaymentService = rentPaymentService;

        H2 title = new H2("Reports");

        Button generateReportButton = new Button("Generate Overdue Payments Report", event -> {
            long overdueCount = rentPaymentService.getOverduePayments().size();
            Notification.show("Overdue Payments: " + overdueCount, 3000, Notification.Position.MIDDLE);
        });

        add(title, generateReportButton);
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setSizeFull();
    }
}