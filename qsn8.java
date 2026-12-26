package week4;

public class qsn8 {

	public static void main(String[] args) {
		try {
			System.out.println("Outer try block started.");

			try {
				System.out.println("Inner try block started.");
				int result = 10 / 0; // ArithmeticException
				System.out.println(result);
			} catch (ArrayIndexOutOfBoundsException e) {
				// this won't catch the ArithmeticException thrown above
				System.out.println("Inner catch: ArrayIndexOutOfBoundsException");
			}

			System.out.println("This line never runs - the exception already escaped the inner try.");

		} catch (ArithmeticException e) {
			// the outer try-catch catches the exception that the inner one couldn't handle
			System.out.println("Outer catch: caught ArithmeticException - " + e.getMessage());
		}

		System.out.println("Program finished normally.");
	}
}
