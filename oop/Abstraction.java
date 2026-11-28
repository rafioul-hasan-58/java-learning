
package oop;

// Abstract class
abstract class ATM {

    // What ATM can do
    abstract void withdraw();

    // Normal method
    void checkBalance() {
        System.out.println("Your balance is 50000");
    }
}

// Actual implementation
class MyATM extends ATM {

    @Override
    void withdraw() {
        System.out.println("Processing withdrawal...");
        System.out.println("Please collect your money!");
    }
}

public class Abstraction {

    public static void main(String[] args) {

        MyATM atm = new MyATM();

        atm.checkBalance();
        atm.withdraw();
    }
}
