package vallegrande.edu.pe.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Menu {
    private int id;
    private Date date;
    private String mealDescription;
    private String type; // breakfast, lunch, snack
    private Timestamp createdAt;

    public Menu() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getMealDescription() { return mealDescription; }
    public void setMealDescription(String mealDescription) { this.mealDescription = mealDescription; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
