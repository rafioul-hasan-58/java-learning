package problems;

class BillingCounter {
    double calculateBill(double price, int quantity) {
        return price * quantity;
    }

    double calculateBill(double price, int quantity, double discountPercent) {
        double total = price * quantity;
        double bill = total - (total * discountPercent / 100);
        return bill;
    }

    double calculateBill(double[] prices) {
        double sum = 0;
        for (int i = 0; i < prices.length; i++) {
            sum += prices[i];
        }
        return sum;
    }

    double calculateBill(double price, int quantity, double discountPercent, double vatPercent) {
        double total = price * quantity;
        double bill = total - (total * discountPercent / 100);
        return bill + (bill * vatPercent / 100);
    }
}

public class Problem3 {
    public static void main(String[] args) {
        BillingCounter counter = new BillingCounter();

        System.out.println("Normal Bill: " +
                counter.calculateBill(50.0, 4));

        System.out.println("Discount Bill: " +
                counter.calculateBill(50.0, 4, 10));

        System.out.println("Array Bill: " +
                counter.calculateBill(new double[] { 20, 30, 50 }));

        System.out.println("Discount + VAT Bill: " +
                counter.calculateBill(50.0, 4, 10, 5));
    }
}
