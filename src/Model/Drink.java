/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *It serves as a blueprint for drink objects, encapsulating all necessary
 * attributes required for the inventory management system.
 * @author oscarkafle
 */
public class Drink {
    // Using private access modifiers to protect data integrity, ensuring 
    // that attributes can only be accessed or modified via public methods.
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

    //The unique identifier of the drink
    public String getDrinkId() { return drinkId; }
    
    //The name used during Linear and Binary Search operations
    public String getDrinkName() { return drinkName; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    //Current stock level, checked before adding to the Order Queue
    public int getQuantity() { return quantity; }

    public void setDrinkName(String drinkName) { this.drinkName = drinkName; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}

