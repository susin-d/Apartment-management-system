package com.example.apartmentmanagementsystem.service;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private UiService uiService;

    public void sendNotificationToUser(String username, String message) {
        List<UI> uis = uiService.getUisForUser(username);
        for (UI ui : uis) {
            ui.access(() -> {
                Notification notification = new Notification(message, 5000, Notification.Position.TOP_END);
                notification.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
                notification.open();
            });
        }
    }

    public void sendErrorNotificationToUser(String username, String message) {
        List<UI> uis = uiService.getUisForUser(username);
        for (UI ui : uis) {
            ui.access(() -> {
                Notification notification = new Notification(message, 5000, Notification.Position.TOP_END);
                notification.addThemeVariants(NotificationVariant.LUMO_ERROR);
                notification.open();
            });
        }
    }
}