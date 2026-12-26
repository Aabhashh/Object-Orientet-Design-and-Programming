
package WorkShop4;

// First custom exception
class InvalidAgeException extends Exception {

    InvalidAgeException(String message) {
        super(message);
    }
}

// Second custom exception
class InvalidMarksException extends Exception {

    InvalidMarksException(String message) {
        super(message);
    }
}

public class MultipleCustomExceptions {

    // Method to check age
    static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("Age is valid.");
    }

    // Method to check marks
    static void checkMarks(int marks) throws InvalidMarksException {

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100.");
        }

        System.out.println("Marks are valid.");
    }

    public static void main(String[] args) {

        try {
            checkAge(16);
        } catch (InvalidAgeException e) {
            System.out.println("Age Error: " + e.getMessage());
        }

        try {
            checkMarks(120);
        } catch (InvalidMarksException e) {
            System.out.println("Marks Error: " + e.getMessage());
        }
    }
}
