package WorkShop4;

public class NestedTryCatch {

    public static void main(String[] args) {
    	
    	try {
    	    System.out.println("Outer try block started");

    	}
    	catch (ArithmeticException e) {
    	    System.out.println("Outer catch: " + e.getMessage());
    	}
    	
    	try {
    	    int result = 10 / 0;
    	    System.out.println(result);
    	}
    	catch (ArithmeticException e) {
    	    System.out.println("Inner catch: Cannot divide by zero!");
    	}

    }
}