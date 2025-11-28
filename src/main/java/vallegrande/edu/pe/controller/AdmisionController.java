package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Admission;
import vallegrande.edu.pe.service.AdmissionService;

import java.util.List;

public class AdmisionController {
    private final AdmissionService service;

    public AdmisionController() {
        this.service = new AdmissionService();
    }

    public List<Admission> getAll() {
        try {
            return service.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void create(Admission admission) {
        try {
            service.create(admission);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear admisión: " + e.getMessage());
        }
    }

    public void update(Admission admission) {
        try {
            service.update(admission);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar admisión: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar admisión: " + e.getMessage());
        }
    }
}
