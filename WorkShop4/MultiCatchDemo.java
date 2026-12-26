
package WorkShop4;

public class MultiCatchDemo {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};

        try {
            int result = 10 / 0;
            System.out.println(result);

            System.out.println(numbers[5]);
        }
        catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception occurred: " + e);
        }

        System.out.println("Program continues...");
    }
}
