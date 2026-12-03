package problems;


class Person {
    String name;
    String id;

    Person(String name, String id) {
        this.name = name;
        this.id = id;
    }

    void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

class Employee extends Person {
    int baseSalary;

    Employee(String name, String id, int baseSalary) {
        super(name, id);
        this.baseSalary = baseSalary;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Base Salary: " + baseSalary);
    }

}

class Professor extends Employee {
    String department;
    int researchPapers;

    Professor(String name, String id, int baseSalary, String department, int researchPapers) {
        super(name, id, baseSalary);
        this.department = department;
        this.researchPapers = researchPapers;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Research Papers: " + researchPapers);
        System.out.println("Total Salary:" + (baseSalary + (researchPapers * 1000)));
    }
}

public class Problem1 {

    public static void main(String[] args) {
        Professor p = new Professor("Rafioul Hasan", "rh-58", 70000, "CSE", 10);
        p.displayInfo();
    }
}
