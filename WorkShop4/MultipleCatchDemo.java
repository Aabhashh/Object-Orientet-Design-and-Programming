package WorkShop4;

public class MultipleCatchDemo {

    public static void main(String[] args) {
    	int a = 10;
    	int b = 0;

    	int[] numbers = {10, 20, 30};

    	String name = null;
    	
    	
    	try {
    	    int result = a / b;
    	    System.out.println("Result: " + result);
    	}
    	
    	catch (ArithmeticException e) {
    	    System.out.println("Arithmetic Exception: Cannot divide by zero!");
    	}
    	catch (ArrayIndexOutOfBoundsException e) {
    	    System.out.println("Array Exception: Invalid index!");
    	}
    	catch (NullPointerException e) {
    	    System.out.println("Null Exception: Object is null!");
    	}

    }
}