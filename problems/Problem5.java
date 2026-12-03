package problems;

class Account {
    double balance;

    boolean withdraw(double amount) {

        if (balance > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn" + " " + amount);
            return true;
        } else {
            System.out.println("Insufficient balance");
        }
        return false;

    }

    double calculateMonthlyInterest() {
        return balance * 2 / 100;
    }
}

class SavingsAccount extends Account {
    @Override
    boolean withdraw(double amount) {
        boolean success = super.withdraw(amount);

        if (success) {
            balance -= 10;
            System.out.println("Withdrawal fee: 10");

        }

        return success;
    }

    @Override
    double calculateMonthlyInterest() {
        return balance * 5 / 100;
    }
}

class StudentAccount extends Account {

    @Override
    boolean withdraw(double amount) {
        if (balance + 500 >= amount) {
            balance -= amount;
            System.out.println("Withdrawn" + " " + amount);
            return true;
        } else {
            System.out.println("Insufficient balance");
        }
        return false;
    }

    @Override
    double calculateMonthlyInterest() {
        return 0.0;
    }
}

public class Problem5 {
    public static void main(String[] args) {
        Account account = new Account();
        SavingsAccount savings = new SavingsAccount();
        StudentAccount student = new StudentAccount();
        // assign balance
        account.balance = 1000;
        savings.balance = 1000;
        student.balance = 1000;

        Account[] accounts = { account, savings, student };

        for(Account acc: accounts){
            acc.withdraw(1200);
            System.out.println("Balance: " + acc.balance);
            System.out.println("Monthly Interest: " + acc.calculateMonthlyInterest());
            System.out.println("-------------------");
        }
    }
}
