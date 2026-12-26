package week4;

public class qsn1 {

	// Causes a StackOverflowError - this is an Error, not an Exception
	public static void causeError() {
		causeError(); // infinite recursion, eventually blows the call stack
	}

	public static void main(String[] args) {

		// ---- Exception example ----
		// Exceptions are problems caused by the program's own logic.
		// They're meant to be caught and the program can recover from them.
		try {
			int result = 10 / 0; // ArithmeticException
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println("Caught an Exception: " + e);
			System.out.println("Exceptions come from the application's own logic (like dividing by zero) and we can recover from them.");
		}

		System.out.println();

		// ---- Error example ----
		// Errors are serious problems with the JVM/environment itself.
		// They are NOT meant to be caught in real programs, but we catch it here just to show it exists.
		try {
			causeError();
		} catch (StackOverflowError e) {
			System.out.println("Caught an Error: " + e);
			System.out.println("Errors are serious environment-level problems (like running out of stack space) that a program normally cannot recover from.");
		}

		System.out.println("\nSummary: Exception = recoverable problem from the app's own code. Error = serious problem from the JVM/environment, not meant to be handled.");
	}
}
