
package WorkShop4;

import java.io.FileReader;
import java.io.IOException;

public class ThrowAndThrowsDemo {

    // Demonstrating throw keyword
    static void checkAge(int age) {

        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above.");
        }

        System.out.println("You are eligible.");
    }

    // Demonstrating throws keyword
    static void readFile() throws IOException {

        FileReader reader = new FileReader("sample.txt");

        System.out.println("File opened successfully.");

        reader.close();
    }

    public static void main(String[] args) {

        // Handling exception from throw
        try {
            checkAge(16);
        } catch (IllegalArgumentException e) {
            System.out.println("Throw Example: " + e.getMessage());
        }

        // Handling exception from throws
        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Throws Example: " + e.getMessage());
        }

        System.out.println("Program completed.");
    }
}
z