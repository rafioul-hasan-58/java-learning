
package problems;

class Student {
    private final int roll;
    private String name;
    private int mathMarks;
    private int physicsMarks;
    private int chemistryMarks;

    Student(int roll, String name, int mathMarks,
            int physicsMarks, int chemistryMarks) {

        if (mathMarks < 0 || mathMarks > 100 ||
            physicsMarks < 0 || physicsMarks > 100 ||
            chemistryMarks < 0 || chemistryMarks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100!");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty!");
        }

        this.roll = roll;
        this.name = name.trim();
        this.mathMarks = mathMarks;
        this.physicsMarks = physicsMarks;
        this.chemistryMarks = chemistryMarks;
    }

    // Getters
    int getRoll() {
        return roll;
    }

    String getName() {
        return name;
    }

    // Set Math Marks
    void setMathMarks(int mathMark) {
        if (mathMark < 0 || mathMark > 100) {
            System.out.println("Invalid Math mark!");
            return;
        }
        this.mathMarks = mathMark;
    }

    // Set Physics Marks
    void setPhysicsMarks(int physicsMarks) {
        if (physicsMarks < 0 || physicsMarks > 100) {
            System.out.println("Invalid Physics mark!");
            return;
        }
        this.physicsMarks = physicsMarks;
    }

    // Set Chemistry Marks
    void setChemistryMarks(int chemistryMarks) {
        if (chemistryMarks < 0 || chemistryMarks > 100) {
            System.out.println("Invalid Chemistry mark!");
            return;
        }
        this.chemistryMarks = chemistryMarks;
    }

    // Set Name
    void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        this.name = name.trim();
    }

    // Get Total
    int getTotal() {
        return mathMarks + physicsMarks + chemistryMarks;
    }

    // Get Average
    double getAverage() {
        return getTotal() / 3.0;
    }

    // Get Grade
    String getGrade() {
        if (mathMarks < 33 || physicsMarks < 33 || chemistryMarks < 33) {
            return "F";
        }

        int average = (int) getAverage();

        switch (average / 10) {
            case 10:
            case 9:
            case 8:
                return "A+";

            case 7:
                return "A";

            case 6:
                return "B";

            case 5:
                return "C";

            default:
                return "F";
        }
    }

    // Return a defensive copy
    int[] getMarks() {
        return new int[] {
            mathMarks,
            physicsMarks,
            chemistryMarks
        };
    }

    // Display Student Information
    void displayInfo() {
        System.out.println("Roll: " + roll);
        System.out.println("Name: " + name);
        System.out.println("Math: " + mathMarks);
        System.out.println("Physics: " + physicsMarks);
        System.out.println("Chemistry: " + chemistryMarks);
        System.out.println("Total: " + getTotal());
        System.out.println("Average: " + getAverage());
        System.out.println("Grade: " + getGrade());
    }
}

public class Problem8 {
    public static void main(String[] args) {

        Student stu = new Student(
            772462,
            "Rafioul Hasan",
            90, 70, 80
        );

        // Display information
        stu.displayInfo();

        System.out.println("\n--- Testing Setters ---");

        // Valid update
        stu.setMathMarks(95);

        // Invalid update
        stu.setPhysicsMarks(150);

        // Name update
        stu.setName("  Sourob  ");

        stu.displayInfo();

        System.out.println("\n--- Testing Defensive Copying ---");

        int[] copiedMarks = stu.getMarks();

        // Modify returned copy
        copiedMarks[0] = 10;

        System.out.println("Modified copy: " + copiedMarks[0]);

        // Actual student marks remain unchanged
        System.out.println("Actual Math Marks: " + stu.getMarks()[0]);
    }
}
