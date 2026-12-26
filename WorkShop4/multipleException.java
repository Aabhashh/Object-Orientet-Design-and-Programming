package WorkShop4;

public class multipleException {
	public static void main(String[] args) {
		int a = 10;
		int b = 2;

		int[] numbers = {10, 20, 30,40,50,60,70};

		String name = null;
		
		
		try {
		    int result = a / b;
		    System.out.println(result);

		    System.out.println(numbers[5]);

		    System.out.println(name.length());
		}
		
		catch (ArithmeticException e) {
		    System.out.println("Cannot divide by zero!");
		}
		catch (ArrayIndexOutOfBoundsException e) {
		    System.out.println("Invalid array index!");
		}
		catch (NullPointerException e) {
		    System.out.println("Cannot access a null object!");
		}
		
	}

}
