package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.User;
import vallegrande.edu.pe.service.UserService;

import java.util.List;

public class UsuarioController {
    private final UserService service;

    public UsuarioController() {
        this.service = new UserService();
    }

    public List<User> getAll() {
        try {
            return service.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void create(User user) {
        try {
            service.create(user);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear usuario: " + e.getMessage());
        }
    }

    public void update(User user) {
        try {
            service.update(user);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar usuario: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar usuario: " + e.getMessage());
        }
    }
}
