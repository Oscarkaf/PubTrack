/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import javax.swing.JTable;
/**
 *
 * @author oscarkafle
 */
public interface DrinkView {

    String getDrinkId();
    String getDrinkName();
    String getCategory();
    String getPrice();
    String getQuantity();

    JTable getDrinkTable();

    void clearDrinkFields();
}
