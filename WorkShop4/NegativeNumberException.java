
package WorkShop4;

import java.util.Scanner;

class NegativeNumberException extends Exception {

    NegativeNumberException(String message) {
        super(message);
    }
}

public class NegativeNumberExceptionDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        try {
            if (number < 0) {
                throw new NegativeNumberException("Negative numbers are not allowed!");
            }

            System.out.println("Your number is: " + number);
        }
        catch (NegativeNumberException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}
