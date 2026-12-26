
package WorkShop4;

public class RethrowException {

    static void checkNumber() {

        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {

            System.out.println("Exception caught in checkNumber()");

            // Rethrowing the exception
            throw e;
        }
    }

    public static void main(String[] args) {

        try {
            checkNumber();
        }
        catch (ArithmeticException e) {
            System.out.println("Exception handled in main(): " + e);
        }

        System.out.println("Program continues...");
    }
}
