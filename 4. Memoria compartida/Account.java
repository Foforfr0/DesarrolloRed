import com.exmaple.SharedMemory.ATM;

package com.exmaple.SharedMemory;

public class Account {

    private int balance;

    public Account(int initBalance) {
        this.balance = initBalance;
    }

    public int getBalance() {
        return balance;
    }

    public void accountWithdrawal(int cash) {
        balance -= cash;
    }

}