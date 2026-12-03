
package oop;

// Class 1
class BankAccount {

    private double balance = 50000;

    // Getter
    public double getBalance() {
        return balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount; //balace=balance+amount;
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

// Class 2
public class Encapsulation {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();
        // account.deposit(500);

        System.out.println("Current Balance: " + account.getBalance());
    }
}
