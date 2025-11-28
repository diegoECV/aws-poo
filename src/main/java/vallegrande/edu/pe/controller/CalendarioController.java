package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Event;
import vallegrande.edu.pe.service.EventService;

import java.util.List;

public class CalendarioController {
    private final EventService service;

    public CalendarioController() {
        this.service = new EventService();
    }

    public List<Event> getAll() {
        try {
            return service.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void create(Event event) {
        try {
            service.create(event);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear evento: " + e.getMessage());
        }
    }

    public void update(Event event) {
        try {
            service.update(event);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar evento: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar evento: " + e.getMessage());
        }
    }
}
