package WorkShop4;

public class checkedUnchecked {
	public static void main(String[] args) {
		// Checked Exception
		try {
		    Thread.sleep(1000);
		    System.out.println("Checked Exception handled!");
		}
		catch (InterruptedException e) {
		    System.out.println("Interrupted Exception occurred!");
		}
		
		// Unchecked Exception
		try {
		    int result = 10 / 0;
		    System.out.println(result);
		}
		catch (ArithmeticException e) {
		    System.out.println("Unchecked Exception handled!");
		}
		
	}

}
