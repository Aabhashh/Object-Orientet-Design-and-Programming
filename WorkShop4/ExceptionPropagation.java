
package WorkShop4;

public class ExceptionPropagation {

    // Method that throws an exception
    static void method1() throws InterruptedException {
        System.out.println("Inside method1");

        Thread.sleep(1000);

        System.out.println("Method1 completed");
    }

    // Calling method
    static void method2() throws InterruptedException {
        System.out.println("Inside method2");

        method1();
    }

    public static void main(String[] args) {

        try {
            method2();
        }
        catch (InterruptedException e) {
            System.out.println("Exception handled in main: " + e);
        }

        System.out.println("Program continues...");
    }
}
