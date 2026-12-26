package week4;

public class qsn10 {

	// this method declares with "throws" that it might throw a checked exception,
	// instead of handling it itself
	public static int divide(int a, int b) throws ArithmeticException {
		return a / b;
	}

	public static void main(String[] args) {
		try {
			int result = divide(10, 0);
			System.out.println("Result: " + result);
		} catch (ArithmeticException e) {
			// the calling method (main) handles the exception instead
			System.out.println("Caught in main: " + e.getMessage());
		}
	}
}
