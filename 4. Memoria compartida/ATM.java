package com.exmaple.SharedMemory;

public class ATM implements Runnable {

    private Account account;

    public ATM(int initialBalance) {
        account = new Account(initialBalance);
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            withdrawMoney(10);
            if (account.getBalance() < 0) {
                System.out.println("Su cuenta tiene saldo negativo");
            }
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
            }
        }
    }

    private void withdrawMoney(int cash) {
        if (account.getBalance() >= cash) {
            System.out.println("Saldo actual: " + account.getBalance());
            System.out.println("El usuario " + Thread.currentThread().getName() + " está retirando $" + cash + " USD");
            account.accountWithdrawal(cash);
            System.out.println("Retiro exitoso");
            System.out.println("El nuevo saldo es: $" + account.getBalance() + " USD\n");
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
}