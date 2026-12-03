
package oop;

interface AnimalType {
    void eat();

    void sleep();

    void sex();
}

// Parent class
class Animal implements AnimalType {

    public void eat() {
        System.out.println("Animal is eating");
    }

    public void sleep() {
        System.out.println("Animal is sleeping");
    }

    public void sex() {
        System.out.println("Animal is f****");
    }
}

// Child class
class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Inheritance {

    public static void main(String[] args) {

        Dog dog = new Dog();

        // Inherited methods
        dog.eat();
        dog.sleep();

        // Dog's own method
        dog.bark();
    }
}
