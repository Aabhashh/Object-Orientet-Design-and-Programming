
package WorkShop4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFileDemo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String fileName = input.nextLine();

        try (Scanner fileReader = new Scanner(new File(fileName))) {

            System.out.println("\nFile Content:");

            while (fileReader.hasNextLine()) {
                System.out.println(fileReader.nextLine());
            }

        } catch (FileNotFoundException e) {

            System.out.println("File not found: " + fileName);

        }

        input.close();
    }
}
