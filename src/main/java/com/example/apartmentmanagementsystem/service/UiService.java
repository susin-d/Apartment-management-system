package com.example.apartmentmanagementsystem.service;

import com.vaadin.flow.component.UI;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class UiService {

    private final ConcurrentHashMap<String, List<UI>> userUis = new ConcurrentHashMap<>();

    public void registerUi(String username, UI ui) {
        userUis.computeIfAbsent(username, k -> new CopyOnWriteArrayList<>()).add(ui);
        ui.addDetachListener(event -> unregisterUi(username, ui));
    }

    public void unregisterUi(String username, UI ui) {
        List<UI> uis = userUis.get(username);
        if (uis != null) {
            uis.remove(ui);
            if (uis.isEmpty()) {
                userUis.remove(username);
            }
        }
    }

    public List<UI> getUisForUser(String username) {
        return userUis.getOrDefault(username, List.of());
    }
}