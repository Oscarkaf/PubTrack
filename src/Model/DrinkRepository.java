/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.LinkedList;
/**
 *
 * @author oscarkafle
 */
public class DrinkRepository {
    //ArrayList for fast indexed access
    private static final ArrayList<Drink> drinks = new ArrayList<>();
    
    
    //LinkedList for the Order system—ideal for frequent adding/removing of elements.
    private static final LinkedList<Drink> orderList = new LinkedList<>();
    
    //Used for the ordering system so the first drink ordered is processed first.
    public void addToOrderQueue(Drink d) {
    orderList.addLast(d); // Queue logic: Add to the end
    }

    //Used for the 'Undo' feature, allowing the user to remove the most recent order.
    public Drink undoLastOrder() {
    if (!orderList.isEmpty()) {
        return orderList.removeLast(); // Stack logic: Remove the most recent item
    }
    return null;
    }

    public LinkedList<Drink> getOrderList() {
    return orderList;
    }

    //binary search 
    //It repeatedly divides the search interval in half.
    public Drink binarySearchByName(String targetName) {
        int low = 0;
        int high = drinks.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int comparison = drinks.get(mid).getDrinkName().compareToIgnoreCase(targetName);

            if (comparison == 0) return drinks.get(mid); // Found exact match
            if (comparison < 0) low = mid + 1;
            else high = mid - 1;
        }
        return null; // Not found
    }
    
    //linear search for partial name matching 
    //It checks every single item in the list sequentially
    public ArrayList<Drink> linearSearchByName(String namePart) {
        ArrayList<Drink> results = new ArrayList<>();
        for (Drink d : drinks) {
            if (d.getDrinkName().toLowerCase().contains(namePart.toLowerCase())) {
                results.add(d);
            }
        }
        return results;
    }
    
    // 3. STACK & QUEUE (Recent Activity & Undo)
    private static final LinkedList<String> activityQueue = new LinkedList<>();
    private static final LinkedList<Drink> undoStack = new LinkedList<>();

    public void enqueueActivity(String msg) {
        activityQueue.addLast(msg); // Enqueue logic
        if (activityQueue.size() > 5) activityQueue.removeFirst(); // Keep only last 5
    }

    public void pushToUndo(Drink d) {
        undoStack.addLast(d); // Push logic (treating end of list as top)
    }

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
    
    // SELECTION SORT by Drink ID
public void selectionSortById() {
    for (int i = 0; i < drinks.size() - 1; i++) {
        int minIndex = i;

        for (int j = i + 1; j < drinks.size(); j++) {
            if (drinks.get(j).getDrinkId()
                .compareToIgnoreCase(drinks.get(minIndex).getDrinkId()) < 0) {
                minIndex = j;
            }
        }

        Drink temp = drinks.get(i);
        drinks.set(i, drinks.get(minIndex));
        drinks.set(minIndex, temp);
    }
}

// order list sorted by price 
public void sortOrdersByPrice() {
    int n = orderList.size();
    for (int i = 0; i < n - 1; i++) {
        for (int j = 0; j < n - i - 1; j++) {
            // Compare prices
            if (orderList.get(j).getPrice() > orderList.get(j + 1).getPrice()) {
                // Swap the drinks in the LinkedList
                Drink temp = orderList.get(j);
                orderList.set(j, orderList.get(j + 1));
                orderList.set(j + 1, temp);
            }
        }
    }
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
    // MERGE SORT by Drink Name
public void mergeSortByName() {
    if (drinks.size() <= 1) return;
    mergeSort(0, drinks.size() - 1);
}

private void mergeSort(int left, int right) {
    if (left < right) {
        int mid = (left + right) / 2;
        mergeSort(left, mid);
        mergeSort(mid + 1, right);
        merge(left, mid, right);
    }
}

private void merge(int left, int mid, int right) {
    ArrayList<Drink> temp = new ArrayList<>();

    int i = left, j = mid + 1;

    while (i <= mid && j <= right) {
        if (drinks.get(i).getDrinkName()
            .compareToIgnoreCase(drinks.get(j).getDrinkName()) <= 0) {
            temp.add(drinks.get(i++));
        } else {
            temp.add(drinks.get(j++));
        }
    }

    while (i <= mid) temp.add(drinks.get(i++));
    while (j <= right) temp.add(drinks.get(j++));

    for (int k = 0; k < temp.size(); k++) {
        drinks.set(left + k, temp.get(k));
    }
}

}
