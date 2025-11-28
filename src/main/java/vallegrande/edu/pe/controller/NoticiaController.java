package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.News;
import vallegrande.edu.pe.service.NewsService;

import java.util.List;

public class NoticiaController {
    private final NewsService service;

    public NoticiaController() {
        this.service = new NewsService();
    }

    public List<News> getAll() {
        try {
            return service.getAll();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void create(News news) {
        try {
            service.create(news);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al crear noticia: " + e.getMessage());
        }
    }

    public void update(News news) {
        try {
            service.update(news);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar noticia: " + e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            service.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar noticia: " + e.getMessage());
        }
    }
}
