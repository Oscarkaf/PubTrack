/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author oscarkafle
 */
public class Drink {
    private String drinkId;
    private String drinkName;
    private String category;
    private double price;
    private int quantity;

    public Drink(String drinkId, String drinkName, String category, double price, int quantity) {
        this.drinkId = drinkId;
        this.drinkName = drinkName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getDrinkId() { return drinkId; }
    public String getDrinkName() { return drinkName; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setDrinkName(String drinkName) { this.drinkName = drinkName; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}

