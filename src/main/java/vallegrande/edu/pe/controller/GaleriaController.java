package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.GalleryImage;
import vallegrande.edu.pe.service.GalleryService;

import java.util.List;

public class GaleriaController {
    private final GalleryService service;

    public GaleriaController() {
        this.service = new GalleryService();
    }

    public List<GalleryImage> getAll() {
        try {
            return service.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void create(GalleryImage image) {
        try {
            service.create(image);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear imagen: " + e.getMessage());
        }
    }

    public void update(GalleryImage image) {
        try {
            service.update(image);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar imagen: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar imagen: " + e.getMessage());
        }
    }
}
