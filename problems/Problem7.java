package problems;

class BankAccount {
    private String accountNumber;
    private String holderName;
    private String pin;
    private double balance;
    private int pinAttemptCount;
    private boolean isLocked;

    BankAccount(String accountNumber, String holderName, String pin, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balace cannot be negetive!");
        }
        if (pin.length() < 4) {
            throw new IllegalArgumentException("Pin must be at least 4 character!");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = balance;
        this.pinAttemptCount = 0;
        this.isLocked = false;
    }

    // Getters
    String getAccountNumber() {
        return accountNumber;
    }

    String getHolderName() {
        return holderName;
    }

    double getBalance() {
        return balance;
    }

    // Check account lock
    private void checkLock() {
        if (isLocked) {
            throw new IllegalStateException("Account is locked!");
        }
    }

    // Deposit
    void deposit(double amount) {
        checkLock();

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive!");
        }

        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    // Withdraw
    void withdraw(double amount, String enteredPin) {
        checkLock();

        if (!enteredPin.equals(pin)) {
            pinAttemptCount++;

            if (pinAttemptCount >= 3) {
                isLocked = true;
                throw new IllegalStateException("Account locked after 3 incorrect PIN attempts!");
            }

            throw new IllegalArgumentException("Incorrect PIN!");
        }

        // Correct PIN resets consecutive failed attempts
        pinAttemptCount = 0;

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive!");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance!");
        }

        balance -= amount;
        System.out.println("Withdrawn: " + amount);
    }

    // Unlock
    void unlock(String oldPin) {
        if (!oldPin.equals(pin)) {
            throw new IllegalArgumentException("Incorrect PIN! Cannot unlock account.");
        }

        isLocked = false;
        pinAttemptCount = 0;

        System.out.println("Account unlocked successfully!");
    }

    // Change PIN
    void changePin(String oldPin, String newPin) {
        checkLock();

        if (!oldPin.equals(newPin)) {
            throw new IllegalArgumentException("Incorrect old PIN!");
        }

        pin = newPin;
        System.out.println("PIN changed successfully!");
    }

}

public class Problem7 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(
                "ACC101",
                "Sourob",
                "1234",
                5000);

        System.out.println("Account: " + acc.getAccountNumber());
        System.out.println("Holder: " + acc.getHolderName());
        System.out.println("Balance: " + acc.getBalance());

        // Deposit
        acc.deposit(2000);

        // Valid withdrawal
        acc.withdraw(1000, "1234");

        System.out.println("Balance: " + acc.getBalance());

        // Change PIN
        // acc.changePin("1234", "3435");

        // Three incorrect attempts
        try {
            acc.withdraw(500, "1111");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        try {
            acc.withdraw(500, "1111");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        try {
            acc.withdraw(500, "1111");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        // Account is locked
        try {
            acc.deposit(1000);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

        // Unlock
        acc.unlock("1234");

        // Try again
        acc.withdraw(500, "1234");

        System.out.println("Final Balance: " + acc.getBalance());
    }
}
