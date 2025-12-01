package vallegrande.edu.pe.model;

import java.sql.Timestamp;

public class MenuItem {
    private int id;
    private String day;
    private String type;
    private String mealDescription;
    private Timestamp createdAt;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getMealDescription() { return mealDescription; }
    public void setMealDescription(String mealDescription) { this.mealDescription = mealDescription; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
