/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
/**
 *
 * @author oscarkafle
 */
public class DrinkRepository {
    private static final ArrayList<Drink> drinks = new ArrayList<>();

    public boolean addDrink(Drink drink) {
        if (findById(drink.getDrinkId()) != null) {
            return false; // duplicate
        }
        drinks.add(drink);
        return true;
    }

    public Drink findById(String id) {
        for (Drink d : drinks) {
            if (d.getDrinkId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        return null;
    }
    
    public Drink searchById(String id) {
    return findById(id);
    }
    public void sortByCategory() {
    drinks.sort((a, b) ->
        a.getCategory().compareToIgnoreCase(b.getCategory())
    );
}

    public boolean deleteDrink(String id) {
        Drink d = findById(id);
        if (d != null) {
            drinks.remove(d);
            return true;
        }
        return false;
    }

    public static ArrayList<Drink> getAllDrinks() {
    return drinks;
}
}
