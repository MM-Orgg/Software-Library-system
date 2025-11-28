package edu.univ.lms.domain;

public class Fine {

    private int balance = 0;

    public int getBalance() {
        return balance;
    }
    public void add(int amount){
    	balance += amount;}

    public void pay(int amount){
        balance = Math.max(0,balance-amount);
    }
}
