package WorkShop4;

public class exceptionHierarchy {
	
	public static void main(String[] args) {
		// Exception example (Unchecked Exception)
		try {
		    int result = 10 / 0;
		}
		catch (ArithmeticException e) {
		    System.out.println("RuntimeException: ArithmeticException");
		}

		//  Checked Exception example
		try {
		    Thread.sleep(1000);
		}
		catch (InterruptedException e) {
		    System.out.println("Exception: InterruptedException");
		}

		// Error example
		try {
		    throw new StackOverflowError("Example of Error");
		}
		catch (StackOverflowError e) {
		    System.out.println("Error: StackOverflowError");
		}
		
	}

}
