
package problems;

class Vehicle {
    int regNo;
    String brand;
    int dailyRate;

    Vehicle(int regNo, String brand, int dailyRate) {
        this.regNo = regNo;
        this.brand = brand;
        this.dailyRate = dailyRate;
        System.out.println("Vehicle constructor called");
    }

    // Parent rent calculation
    double calculateRent(int days) {
        return dailyRate * days;
    }
}

class Car extends Vehicle {
    int seats;

    Car(int regNo, String brand, int dailyRate, int seats) {
        super(regNo, brand, dailyRate);
        this.seats = seats;
        System.out.println("Car constructor called");
    }
}

class Truck extends Vehicle {
    int loadCapacityKg;

    Truck(int regNo, String brand, int dailyRate, int loadCapacityKg) {
        super(regNo, brand, dailyRate);
        this.loadCapacityKg = loadCapacityKg;
        System.out.println("Truck constructor called");
    }

    // Override parent's method
    @Override
    double calculateRent(int days) {
        return super.calculateRent(days) + (500 * days);
    }
}

public class Problem2 {
    public static void main(String[] args) {

        Car car = new Car(101, "Toyota", 2000, 5);

        System.out.println();

        Truck truck = new Truck(102, "Volvo", 5000, 10000);

        System.out.println();

        System.out.println("Car rent for 3 days: " +
                car.calculateRent(3));

        System.out.println("Truck rent for 2 days: " +
                truck.calculateRent(2));
    }
}
