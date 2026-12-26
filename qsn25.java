package week4;

public class qsn25 {

	// "throws" goes in a method's SIGNATURE - it just warns callers that this
	// method might produce this exception; it doesn't create the exception itself.
	public static void riskyMethod(int number) throws ArithmeticException {
		if (number == 0) {
			// "throw" is the actual keyword that creates and raises the exception, right here.
			throw new ArithmeticException("number was zero");
		}
		System.out.println("100 / " + number + " = " + (100 / number));
	}

	public static void caller() {
		try {
			riskyMethod(0);
		} catch (ArithmeticException e) {
			System.out.println("caller(): caught the exception that riskyMethod() declared with 'throws' and raised with 'throw' - " + e.getMessage());
		}
	}

	public static void main(String[] args) {
		caller();
		System.out.println("\n'throw' actually creates/raises one specific exception instance.");
		System.out.println("'throws' is just part of a method's signature, listing what it might raise, so callers know to handle it.");
	}
}
