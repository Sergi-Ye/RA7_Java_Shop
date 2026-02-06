/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.Scanner;
/**
 *
 * @author Sergi
 */
public class Client extends Person implements main.Payable{
    static Scanner scanner = new Scanner(System.in);
    
    private int memberId;
    private Amount balance;
    
    final int MEMBER_ID = 456;
    final Amount BALANCE = new Amount(50.00);
    
    public Client(String name){
        super(name);
        memberId = MEMBER_ID;
        balance = BALANCE;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public Amount getBalance() {
        return balance;
    }

    public void setBalance(Amount balance) {
        this.balance = balance;
    }

    
    @Override
    public boolean pay(Amount amount) {  
        if(this.balance.getValue() < amount.getValue()){
            System.out.println("Saldo insuficiente");
            return false;
        }
        return true;
    }

}
