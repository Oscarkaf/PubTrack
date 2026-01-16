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
public class EmployeeRepository {
    private ArrayList<Employee> employees = new ArrayList<>();

    public boolean add(Employee e) {
        if (findById(e.getId()) != null) return false;
        employees.add(e);
        return true;
    }

    public Employee findById(String id) {
        for (Employee e : employees) {
            if (e.getId().equalsIgnoreCase(id)) return e;
        }
        return null;
    }

    public boolean remove(String id) {
        Employee e = findById(id);
        if (e == null) return false;
        employees.remove(e);
        return true;
    }

    public ArrayList<Employee> getAll() {
        return employees;
    }
    
    public void sortByShift() {
    for (int i = 0; i < employees.size(); i++) {
        for (int j = 0; j < employees.size() - 1; j++) {
            if (employees.get(j).getShift()
                .compareToIgnoreCase(employees.get(j + 1).getShift()) > 0) {

                Employee temp = employees.get(j);
                employees.set(j, employees.get(j + 1));
                employees.set(j + 1, temp);
            }
        }
    }
}
}
