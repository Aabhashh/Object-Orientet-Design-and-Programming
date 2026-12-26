package WorkShop4;

import java.util.Scanner;

public class ThrowDemo {

    public static void main(String[] args) {
    	
    	Scanner sc = new Scanner(System.in);

    	System.out.print("Enter your age: ");
    	int age = sc.nextInt();
    	
    	
    	try {
    	    if (age < 18) {
    	        throw new IllegalArgumentException("Invalid input! Age must be 18 or above.");
    	    }

    	    System.out.println("You are eligible.");
    	}
    	catch (IllegalArgumentException e) {
    	    System.out.println("Exception: " + e.getMessage());
    	}

    	sc.close();

    }
}