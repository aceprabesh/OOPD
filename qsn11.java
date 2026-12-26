package week4;

public class qsn11 {

	public static void main(String[] args) {
		try {
			System.out.println("Try block: about to divide by zero.");
			int result = 10 / 0;
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println("Catch block: caught the exception - " + e.getMessage());
		} finally {
			// finally always runs, whether an exception happened or not
			System.out.println("Finally block: this always executes.");
		}

		System.out.println("Program continues after the try-catch-finally.");
	}
}
