package com.example.apartmentmanagementsystem.view;

import com.example.apartmentmanagementsystem.entity.Role;
import com.example.apartmentmanagementsystem.entity.User;
import com.example.apartmentmanagementsystem.service.UserService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import org.springframework.security.crypto.password.PasswordEncoder;

@Route("register")
@PageTitle("Registration")
@AnonymousAllowed
public class RegistrationView extends VerticalLayout {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public RegistrationView(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;

        H2 title = new H2("Registration");

        TextField username = new TextField("Username");
        EmailField email = new EmailField("Email");
        PasswordField password = new PasswordField("Password");
        PasswordField confirmPassword = new PasswordField("Confirm Password");

        Button registerButton = new Button("Register", event -> {
            if (!password.getValue().equals(confirmPassword.getValue())) {
                Notification.show("Passwords do not match", 3000, Notification.Position.MIDDLE);
                return;
            }
            try {
                User user = new User();
                user.setUsername(username.getValue());
                user.setEmail(email.getValue());
                user.setPassword(passwordEncoder.encode(password.getValue()));
                user.setRole(Role.TENANT); // Default to TENANT
                userService.save(user);
                Notification.show("Registration successful", 3000, Notification.Position.MIDDLE);
                getUI().ifPresent(ui -> ui.navigate("login"));
            } catch (Exception e) {
                Notification.show("Registration failed: " + e.getMessage(), 3000, Notification.Position.MIDDLE);
            }
        });

        FormLayout formLayout = new FormLayout();
        formLayout.add(username, email, password, confirmPassword, registerButton);
        formLayout.setResponsiveSteps(new FormLayout.ResponsiveStep("0", 1));

        add(title, formLayout);
        setAlignItems(Alignment.CENTER);
        setJustifyContentMode(JustifyContentMode.CENTER);
        setSizeFull();
    }
}