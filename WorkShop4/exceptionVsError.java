package WorkShop4;

public class exceptionVsError {
	public static void main(String[] args) {
		
		try {
			int calcu = 10/0;
			System.out.println(calcu);
		}
		catch(ArithmeticException e) {
			System.out.println("Exception occurred: " + e);
		}
		
		try {
			recursiveMethod();
		}
		catch (StackOverflowError e) {
			System.out.println("error occured: " + e);
		 }
		
		int a = 10;
		int b = 0;
		
		try {
			int result = a/b;
			System.out.println("Result: "+ result);
			
		}
		catch (ArithmeticException e) {
			System.out.println("cannot divide by zerooooooooo");
		}
		
		
	}
	static void recursiveMethod() {
		recursiveMethod();
	}

}


