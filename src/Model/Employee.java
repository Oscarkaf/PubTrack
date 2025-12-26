/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author oscarkafle
 */
public class Employee {
    private String id;
    private String name;
    private String shift;
    private String department;

    public Employee(String id, String name, String shift, String department) {
        this.id = id;
        this.name = name;
        this.shift = shift;
        this.department = department;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getShift() { return shift; }
    public String getDepartment() { return department; }

    public void setName(String name) { this.name = name; }
    public void setShift(String shift) { this.shift = shift; }
    public void setDepartment(String department) { this.department = department; }
    
}
