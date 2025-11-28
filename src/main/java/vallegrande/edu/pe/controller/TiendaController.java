package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Product;
import vallegrande.edu.pe.service.ProductService;

import java.util.List;

public class TiendaController {
    private final ProductService service;

    public TiendaController() {
        this.service = new ProductService();
    }

    public List<Product> getAll() {
        try {
            return service.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void create(Product product) {
        try {
            service.create(product);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear producto: " + e.getMessage());
        }
    }

    public void update(Product product) {
        try {
            service.update(product);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar producto: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar producto: " + e.getMessage());
        }
    }
}
