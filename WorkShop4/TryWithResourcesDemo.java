
package WorkShop4;

import java.io.FileReader;
import java.io.IOException;

public class TryWithResourcesDemo {

    public static void main(String[] args) {

        try (FileReader reader = new FileReader("JAVADEMO")) {

            int data;

            while ((data = reader.read()) != -1) {
                System.out.print((char) data);
            }

        }
        catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
