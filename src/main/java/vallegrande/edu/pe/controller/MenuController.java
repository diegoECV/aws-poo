package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Menu;
import vallegrande.edu.pe.service.MenuService;

import java.util.List;

public class MenuController {
    private final MenuService service;

    public MenuController() {
        this.service = new MenuService();
    }

    public List<Menu> getAll() {
        try {
            return service.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void create(Menu menu) {
        try {
            service.create(menu);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear menú: " + e.getMessage());
        }
    }

    public void update(Menu menu) {
        try {
            service.update(menu);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar menú: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar menú: " + e.getMessage());
        }
    }
}
