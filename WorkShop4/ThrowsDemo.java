
package WorkShop4;

public class ThrowsDemo {

    // Method using throws keyword
    static void display() throws InterruptedException {
        System.out.println("Program is sleeping...");

        Thread.sleep(2000);

        System.out.println("Program resumed!");
    }

    public static void main(String[] args) {

        try {
            display();
        }
        catch (InterruptedException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}
