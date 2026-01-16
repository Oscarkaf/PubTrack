/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Model.Drink;
import Model.DrinkRepository;
import View.Admin_page;
import View.Employee_page;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import View.DrinkView;
import java.util.ArrayList;
/**
 *this drinkcontrol is primarly used to handle user interactions from the view and coordinate
 * @author oscarkafle
 */
public class DrinkControl {
    private DrinkView view;
    private DrinkRepository repo;

    public DrinkControl(DrinkView view) {
        this.view = view;
        this.repo = new DrinkRepository();
    }
    //1. CRUD OPERATIONS: handles the create part 
    //extracts data from swing components and validates input types 
    //ensures bo duplication of id has been inserted 
    
    public void addDrink() {
        try {
            String id = view.getDrinkId();
            String name = view.getDrinkName();
            String category = view.getCategory();
            //data validation: ensuring price and quantity are valid number 
            double price = Double.parseDouble(view.getPrice());
            int qty = Integer.parseInt(view.getQuantity());

            if (id.isEmpty() || name.isEmpty()) {
                showError("Drink ID and Name cannot be empty.");
                return;
            }
            Drink drink = new Drink(id, name, category, price, qty);
            
            //logic to prevent duplications 

            if (!repo.addDrink(drink)) {
                showError("Duplicate Drink ID not allowed.");
                return;
            }
            refreshTable();
            clearFields();
        } catch (NumberFormatException e) {
            //exception handling 
            showError("Price and Quantity must be numbers.");
        }
    }

    //handles delete part 
    public void deleteDrink() {
        String id = view.getDrinkId();
        if (!repo.deleteDrink(id)) {
            showError("Drink not found.");
            return;
        }
        refreshTable();
        clearFields();
    }

    //handles the update part 
    //ensures a row is selected in JTable before modifications 
    public void updateDrink() {
        JTable table = view.getDrinkTable();
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            showError("Please select a drink to update.");
            return;
        }
        try {
            String id = view.getDrinkId();
            Drink drink = repo.findById(id);
            if (drink == null) {
                showError("Drink not found.");
                return;
            }
            
            //updating object  state based on current view inputs 
            drink.setDrinkName(view.getDrinkName());
            drink.setCategory(view.getCategory());
            drink.setPrice(Double.parseDouble(view.getPrice()));
            drink.setQuantity(Integer.parseInt(view.getQuantity()));

            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(null, "Updated successfully");
        } catch (Exception e) {
            showError("Invalid input.");
        }
    }

    // 2. SEARCH & SORT 
    
    //This method prioritizes Binary Search (O(log n)) for efficiency,
    //but falls back to Linear Search for partial matches to improve user experience.
    
    public void searchDrink() {
        String searchInput = view.getDrinkName(); 
        if (searchInput.isEmpty()) {
            showError("Please enter a Drink Name to search.");
            return;
        }
        
        DefaultTableModel model = (DefaultTableModel) view.getDrinkTable().getModel();
        model.setRowCount(0);

        repo.mergeSortByName(); // Requirement for Binary Search
        Drink exactMatch = repo.binarySearchByName(searchInput);

        if (exactMatch != null) {
            model.addRow(new Object[]{
                exactMatch.getDrinkId(), exactMatch.getDrinkName(), 
                exactMatch.getCategory(), exactMatch.getPrice(), exactMatch.getQuantity()
            });
            JOptionPane.showMessageDialog(null, "Exact match found via Binary Search!");
        } else {
            // Partial match search using Linear Search as a secondary algorithm
            ArrayList<Drink> partial = repo.linearSearchByName(searchInput);
            if (!partial.isEmpty()) {
                for (Drink d : partial) {
                    model.addRow(new Object[]{
                        d.getDrinkId(), d.getDrinkName(), d.getCategory(), d.getPrice(), d.getQuantity()
                    });
                }
                JOptionPane.showMessageDialog(null, "Partial matches found via Linear Search!");
            } else {
                showError("No matches found.");
                refreshTable();
            }
        }
    }

    //Efficient sorting using Merge Sort algorithm (O(n log n))
    public void sortDrinksByName() {
        repo.mergeSortByName();
        refreshTable();
    }

    //simple sorting using selection sort 
    public void sortDrinksById() {
        repo.selectionSortById();
        refreshTable();
    }

    // 3. ORDER & UNDO (Queue & Stack)
    //Manages drink orders using a Queue (First-In-First-Out).
    //This mimics a real-world scenario where orders are processed in the sequence they arrive
    
    public void orderDrink() {
        JTable table = view.getDrinkTable();
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Select a drink from Available Stocks");
            return;
        }

        String id = table.getValueAt(row, 0).toString();
        Drink d = repo.findById(id);

        if (d != null && d.getQuantity() > 0) {
            d.setQuantity(d.getQuantity() - 1);
            repo.addToOrderQueue(d); // QUEUE: addLast
            refreshTable();
            refreshOrderTable();
        } else {
            JOptionPane.showMessageDialog(null, "Out of stock!");
        }
    }

    //Implements the 'Undo' functionality using a Stack (Last-In-First-Out).
    //This allows users to cancel the most recent action
    public void undoOrder() {
        Drink lastOrdered = repo.undoLastOrder(); // STACK: removeLast
        if (lastOrdered != null) {
            lastOrdered.setQuantity(lastOrdered.getQuantity() + 1);
            refreshTable();
            refreshOrderTable();
            JOptionPane.showMessageDialog(null, "Last order removed (Stack Undo)");
        } else {
            showError("Nothing to undo!");
        }
    }

    //4. TABLE REFRESH LOGIC
    //Synchronizes the JTable with the current state of the ArrayList in the Repository
    
    public void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) view.getDrinkTable().getModel();
        model.setRowCount(0);
        for (Drink d : repo.getAllDrinks()) {
            model.addRow(new Object[]{
                d.getDrinkId(), d.getDrinkName(), d.getCategory(), d.getPrice(), d.getQuantity()
            });
        }
    }

    public void refreshEmployeeTable() {
        refreshTable();
    }
    
    // 1. The Method for the SEARCH Button
    public void handleSearch() {
        String searchInput = view.getDrinkName(); 

        if (searchInput.trim().isEmpty()) {
            showError("Please enter a Drink Name to search.");
            return;
        }
        
        DefaultTableModel model = (DefaultTableModel) view.getDrinkTable().getModel();
        model.setRowCount(0);

        // Required for Binary Search prerequesting sort before the search 
        repo.mergeSortByName(); 
        Drink found = repo.binarySearchByName(searchInput);

        if (found != null) {
            // Find ALL items with this name (for  "Multiple Tuborgs" fix)
            ArrayList<Drink> allMatches = repo.linearSearchByName(searchInput);
            for (Drink d : allMatches) {
                model.addRow(new Object[]{
                    d.getDrinkId(), d.getDrinkName(), d.getCategory(), d.getPrice(), d.getQuantity()
                });
            }
            JOptionPane.showMessageDialog(null, "Search Complete! Found " + allMatches.size() + " match(es).");
        } else {
            showError("No matches found for: " + searchInput);
            refreshTable();
        }
    }

    // 2. The Method for the SORT Button
    public void handleSort() {
        repo.mergeSortByName(); // High-efficiency O(n log n) sort
        refreshTable();
        JOptionPane.showMessageDialog(null, "Inventory sorted by Name successfully!");
    }
    
    public void searchOrSort() {
    String input = view.getDrinkName().trim();

    // If the field is empty, the user clearly wants to SORT.
    if (input.isEmpty()) {
        repo.mergeSortByName(); // Requirement for O(n log n) 
        refreshTable();
        JOptionPane.showMessageDialog(null, "Inventory sorted by Name successfully!");
        return; 
    }

    // If there IS text, the user clearly wants to SEARCH.
    DefaultTableModel model = (DefaultTableModel) view.getDrinkTable().getModel();
    model.setRowCount(0);

    repo.mergeSortByName(); // Sort before Binary Search
    Drink found = repo.binarySearchByName(input);

    if (found != null) {
        // Collect all matching Tuborgs/Beers etc.
        ArrayList<Drink> allMatches = repo.linearSearchByName(input);
        for (Drink d : allMatches) {
            model.addRow(new Object[]{
                d.getDrinkId(), d.getDrinkName(), d.getCategory(), d.getPrice(), d.getQuantity()
            });
        }
        JOptionPane.showMessageDialog(null, "Search Complete! Found " + allMatches.size() + " match(es) using Binary Search logic.");
    } else {
        // Only show this if they actually typed a name and it wasn't found
        showError("No drinks found with the name: " + input);
        refreshTable();
    }
    }

    //Updates the Order Table (UI) to reflect current pending orders in the Queue.
    private void refreshOrderTable() {
        if (view instanceof Employee_page) {
            Employee_page ep = (Employee_page) view;
            DefaultTableModel model = (DefaultTableModel) ep.getjTable2().getModel();
            model.setRowCount(0);
            for (Drink d : repo.getOrderList()) {
                model.addRow(new Object[]{
                    d.getDrinkId(), d.getDrinkName(), d.getCategory(), d.getPrice(), 1
                });
            }
        }
    }
    
    //sort order list by price 
    
    public void sortOrderListByPrice() {
    if (repo.getOrderList().isEmpty()) {
        showError("The Order List is empty! Nothing to sort.");
        return;
    }
    
    // Call the Linear (Bubble) Sort
    repo.sortOrdersByPrice();
    
    // Update the UI (Bottom Table)
    refreshOrderTable();
    
    JOptionPane.showMessageDialog(null, "Order List sorted by Price (Cheapest to Most Expensive).", "Sort Success", JOptionPane.INFORMATION_MESSAGE);
    }

    // 5. HELPERS
    public void clearFields() {
        view.clearDrinkFields();
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(null, msg, "Message", JOptionPane.INFORMATION_MESSAGE);
    }
}
