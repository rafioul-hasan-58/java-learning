package exception;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String massage) {
        super(massage);
    }
}

public class UsersDefinedException {
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be more than 18!");
        }
        System.out.println("Valid age: " + age);
    }

    public static void main(String[] args) {
        try {
            validateAge(17);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
