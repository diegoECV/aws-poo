package vallegrande.edu.pe.model;

public class Menu {
    private int id;
    private String dayOfWeek; // Lunes, Martes, etc.
    private String type; // ALMUERZO, REFRIGERIO
    private String description;

    public Menu() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
