package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.service.UserService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Route("profile")
@PageTitle("Profile")
@AnonymousAllowed
public class ProfileView extends VerticalLayout {

    private final UserService userService;

    public ProfileView(UserService userService) {
        this.userService = userService;

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

        H2 title = new H2("Profile");

        TextField usernameField = new TextField("Username");
        usernameField.setValue(user.getUsername());
        usernameField.setReadOnly(true); // Username not editable

        EmailField emailField = new EmailField("Email");
        emailField.setValue(user.getEmail());

        Button saveButton = new Button("Save", event -> {
            user.setEmail(emailField.getValue());
            try {
                userService.save(user);
                Notification.show("Profile updated", 3000, Notification.Position.MIDDLE);
            } catch (Exception e) {
                Notification.show("Update failed: " + e.getMessage(), 3000, Notification.Position.MIDDLE);
            }
        });

        FormLayout formLayout = new FormLayout();
        formLayout.add(usernameField, emailField, saveButton);
        formLayout.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1));

        add(title, formLayout);
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setSizeFull();
    }
}