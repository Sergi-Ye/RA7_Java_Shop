/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Sergi
 */
public class Employee extends Person implements main.Logable {
    
    private int employeeld;
    private String password;
    
    final int EMPLOYEE_ID = 123;
    final String PASSWORD = "test";
    
    public Employee(String name, int employeeld, String password) {
        super(name);
        this.employeeld = employeeld;
        this.password = password;
    }

    public int getEmployeeld() {
        return employeeld;
    }

    public void setEmployeeld(int employeeld) {
        this.employeeld = employeeld;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean login(int user, String password) {
        if(user == EMPLOYEE_ID && password.equals(PASSWORD)){
            return true;
        }
        return false;
    }
    
    
    
}
