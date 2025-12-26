/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Model.Drink;
import Model.DrinkRepository;
import View.Admin_page;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import View.DrinkView;
/**
 *
 * @author oscarkafle
 */
public class DrinkControl {
    private DrinkView view;
    private DrinkRepository repo;

    public DrinkControl(DrinkView view) {
        this.view = view;
        this.repo = new DrinkRepository();
    }
    // ================= ADD =================
    public void addDrink() {
        try {
            String id = view.getDrinkId();
            String name = view.getDrinkName();
            String category = view.getCategory();
            double price = Double.parseDouble(view.getPrice());
            int qty = Integer.parseInt(view.getQuantity());

            // VALIDATIONS (STRICT GUIDELINES)
            if (id.isEmpty() || name.isEmpty()) {
                showError("Drink ID and Name cannot be empty.");
                return;
            }
            if (price <= 0) {
                showError("Price must be greater than 0.");
                return;
            }
            if (qty < 0) {
                showError("Stock quantity cannot be negative.");
                return;
            }
            Drink drink = new Drink(id, name, category, price, qty);

            if (!repo.addDrink(drink)) {
                showError("Duplicate Drink ID not allowed.");
                return;
            }

            refreshTable();
            clearFields();

        } catch (NumberFormatException e) {
            showError("Price and Quantity must be numbers.");
        }
    }
    // ================= DELETE =================
    public void deleteDrink() {
        String id = view.getDrinkId();

        if (!repo.deleteDrink(id)) {
            showError("Drink not found.");
            return;
        }

        refreshTable();
        clearFields();
    }
    // ================= TABLE REFRESH =================
    private void refreshTable() {
    DefaultTableModel model =
        (DefaultTableModel) view.getDrinkTable().getModel();

    model.setRowCount(0);

    for (Drink d : repo.getAllDrinks()) {
        model.addRow(new Object[]{
            d.getDrinkId(),
            d.getDrinkName(),
            d.getCategory(),
            d.getPrice(),
            d.getQuantity()
        });
    }
}
    // ================= CLEAR =================
    public void clearFields() {
        view.clearDrinkFields();
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(
    null,
    msg,
    "Message",
    JOptionPane.INFORMATION_MESSAGE
);

    }
    
    //update here 
    public void updateDrink() {
    JTable table = view.getDrinkTable();
    int selectedRow = table.getSelectedRow();

    if (selectedRow == -1) {
        showError("Please select a drink to update.");
        return;
    }

    try {
        String id = view.getDrinkId();
        String name = view.getDrinkName();
        String category = view.getCategory();
        double price = Double.parseDouble(view.getPrice());
        int qty = Integer.parseInt(view.getQuantity());

        Drink drink = repo.findById(id);

        if (drink == null) {
            showError("Drink not found.");
            return;
        }

        drink.setDrinkName(name);
        drink.setCategory(category);
        drink.setPrice(price);
        drink.setQuantity(qty);

        refreshTable();
        clearFields();

        JOptionPane.showMessageDialog(
            null,
            "Drink updated successfully",
            "Update",
            JOptionPane.INFORMATION_MESSAGE
        );

    } catch (NumberFormatException e) {
        showError("Price and Quantity must be valid numbers.");
    }
}
    public void sortDrinksByCategory() {
    repo.sortByCategory();
    refreshTable();
}

    //searching and sorting 
   public void searchOrSort() {
    String input = view.getDrinkId();

    if (input.isEmpty()) {
        showError("Enter Drink ID");
        return;
    }

    Drink d = repo.findById(input);

    DefaultTableModel model =
        (DefaultTableModel) view.getDrinkTable().getModel();
    model.setRowCount(0);

    if (d != null) {
        model.addRow(new Object[]{
            d.getDrinkId(),
            d.getDrinkName(),
            d.getCategory(),
            d.getPrice(),
            d.getQuantity()
        });
    } else {
        showError("Drink not found");
    }
   }
   public void searchDrink() {
    String id = view.getDrinkId();

    if (id.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Enter Drink ID");
        return;
    }

    Drink d = repo.findById(id);

    DefaultTableModel model =
        (DefaultTableModel) view.getDrinkTable().getModel();
    model.setRowCount(0);

    if (d != null) {
        model.addRow(new Object[]{
            d.getDrinkId(),
            d.getDrinkName(),
            d.getQuantity()
        });
    } else {
        JOptionPane.showMessageDialog(null, "Drink not found");
    }
}
   public void sortDrinksByName() {
    java.util.ArrayList<Drink> list = Model.DrinkRepository.getAllDrinks();

    for (int i = 0; i < list.size() - 1; i++) {
        for (int j = i + 1; j < list.size(); j++) {
            if (list.get(i).getDrinkName()
                .compareToIgnoreCase(list.get(j).getDrinkName()) > 0) {

                Drink temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }
    }
    refreshTable();
}
   public void orderDrink() {
    JTable table = view.getDrinkTable();
    int row = table.getSelectedRow();

    if (row == -1) {
        JOptionPane.showMessageDialog(null, "Select a drink");
        return;
    }

    String id = table.getValueAt(row, 0).toString();
    Drink d = repo.findById(id);

    if (d.getQuantity() <= 0) {
        JOptionPane.showMessageDialog(null, "Out of stock");
        return;
    }

    d.setQuantity(d.getQuantity() - 1);
    refreshTable();
}
   public void refreshEmployeeTable() {
    DefaultTableModel model =
        (DefaultTableModel) view.getDrinkTable().getModel();

    model.setRowCount(0);

    for (Drink d : Model.DrinkRepository.getAllDrinks()) {
        model.addRow(new Object[]{
            d.getDrinkId(),
            d.getDrinkName(),
            d.getQuantity()
        });
    }
}
}


