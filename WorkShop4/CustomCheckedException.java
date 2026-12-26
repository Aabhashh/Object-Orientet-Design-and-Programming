
package WorkShop4;

// Creating a custom checked exception
class MyCheckedException extends Exception {

    MyCheckedException(String message) {
        super(message);
    }
}

public class CustomCheckedException {

    public static void main(String[] args) {

        try {
            // Manually throwing checked exception
            throw new MyCheckedException("This is a checked exception!");
        }
        catch (MyCheckedException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        }

        try {
            // Demonstrating unchecked exception
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }
    }
}
