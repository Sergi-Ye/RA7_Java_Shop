/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Sergi
 */
public class Amount {

    private double value;
    private String currency = "Euro";
    
    public Amount(double value){
        this.value = value;
    }
    
    
    public double getValue() {
        return value;
    }
    public String getCurrency() {
        return currency;
    }
    public void setValue(double value) {
        this.value = value;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }    
    
    @Override
    public String toString() {
        return String.format("%.2f %s", value, currency);
    }
}
