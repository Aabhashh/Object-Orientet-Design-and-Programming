
package WorkShop4;

import java.util.Scanner;

public class UserInputException {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter an integer: ");

            int number = sc.nextInt();

            System.out.println("You entered: " + number);
        }
        catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input! Please enter an integer.");
        }
        finally {
            System.out.println("Program execution completed.");
            sc.close();
        }
    }
}
