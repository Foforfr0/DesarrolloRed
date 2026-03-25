package com.exmaple.SharedMemory;

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM(75);
        Thread us1 = new Thread(atm, "Hugo");
        Thread us2 = new Thread(atm, "Paco");
        Thread us3 = new Thread(atm, "Luis");
        us1.start();
        us2.start();
        us3.start();
    }
}