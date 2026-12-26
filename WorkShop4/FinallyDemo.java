
package WorkShop4;

public class FinallyDemo {

    public static void main(String[] args) {

        try {
            int result = 10 / 0;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("Exception: Cannot divide by zero!");
        }
        finally {
            System.out.println("Finally block always executes.");
        }
    }
}
