/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;
import Model.Employee;
import Model.EmployeeRepository;
import View.Admin_page;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *It manages the administrative logic for employee records, acting as the bridge
 * between the Admin UI and the underlying data repository
 * @author oscarkafle
 */
public class EmployeeControl {
        private Admin_page view;
    private EmployeeRepository repo = new EmployeeRepository();

    public EmployeeControl(Admin_page view) {
        this.view = view;
    }

    /**
     * Handles the 'Create' operation for the Admin Dashboard.
     * Implements validation to ensure no empty fields or duplicate IDs are entered, 
     * Validation and exceptional handling 
     */
    public void hire() {
        String id = view.getEmployeeId();
        String name = view.getEmployeeName();
        String shift = view.getEmployeeShift();
        String dept = view.getEmployeeDepartment();

        //validations for no empty fields 
        if (id.isEmpty() || name.isEmpty()) {
            error("ID and Name required");
            return;
        }

        // Logical Check: Preventing duplicate entries
        if (!repo.add(new Employee(id, name, shift, dept))) {
            error("Duplicate employee ID");
            return;
        }

        refresh();
    }

    //handles the delete part 
    //removes employee record using id 
    public void remove() {
        if (!repo.remove(view.getEmployeeId())) {
            error("Employee not found");
            return;
        }
        refresh();
    }

    //implements basic search functionality 
    public void search() {
        Employee e = repo.findById(view.getEmployeeId());
        if (e == null) {
            error("Employee not found");
            return;
        }
        //providing clear feedback to user 
        
        JOptionPane.showMessageDialog(view,
            e.getName() + " | " + e.getShift() + " | " + e.getDepartment());
    }
    
    //sorts the employee list by shift 
    
     public void sortByShift() {
    String selectedShift = view.getEmployeeShift();

    DefaultTableModel model =
        (DefaultTableModel) view.getEmployeeTable().getModel();
    model.setRowCount(0);

    for (Employee e : repo.getAll()) {
        if (e.getShift().equalsIgnoreCase(selectedShift)) {
            model.addRow(new Object[]{
                e.getId(), e.getName(), e.getShift(), e.getDepartment()
            });
        }
    }
}
    

    //handles the update operations 
     
    public void updateEmployee() {
        Employee e = repo.findById(view.getEmployeeId());
        if (e == null) {
        error("Employee not found");
        return;
        }
        e.setName(view.getEmployeeName());
        e.setShift(view.getEmployeeShift());
        e.setDepartment(view.getEmployeeDepartment());
        
        refresh();
    }
    
    public void clearFields() {
        view.clearEmployeeFields();
    }
    
    private void refresh() {
    DefaultTableModel model =
        (DefaultTableModel) view.getEmployeeTable().getModel();

    model.setRowCount(0);

    for (Employee e : repo.getAll()) {
        model.addRow(new Object[]{
            e.getId(),
            e.getName(),
            e.getShift(),
            e.getDepartment()
        });
    }
}

    private void error(String msg) {
        JOptionPane.showMessageDialog(view, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
