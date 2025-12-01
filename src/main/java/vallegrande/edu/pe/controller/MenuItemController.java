package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.MenuItem;
import vallegrande.edu.pe.service.MenuItemService;
import java.util.List;

public class MenuItemController {
    private MenuItemService menuItemService;

    public MenuItemController() {
        this.menuItemService = new MenuItemService();
    }

    public void createMenuItem(MenuItem menuItem) {
        menuItemService.createMenuItem(menuItem);
    }

    public MenuItem getMenuItemById(int id) {
        return menuItemService.getMenuItemById(id);
    }

    public List<MenuItem> getAllMenuItems() {
        return menuItemService.getAllMenuItems();
    }

    public void updateMenuItem(MenuItem menuItem) {
        menuItemService.updateMenuItem(menuItem);
    }

    public void deleteMenuItem(int id) {
        menuItemService.deleteMenuItem(id);
    }
}
