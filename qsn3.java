package week4;

import java.io.IOException;

public class qsn3 {

	/*
	 * Java Exception Hierarchy (simplified):
	 *
	 * java.lang.Object
	 *   └── java.lang.Throwable
	 *        ├── java.lang.Error                     (serious JVM/environment problems, not meant to be caught)
	 *        │     ├── StackOverflowError
	 *        │     └── OutOfMemoryError
	 *        │
	 *        └── java.lang.Exception                 (problems a program can recover from)
	 *              ├── Checked Exceptions             (must be declared with "throws" or caught, checked at compile time)
	 *              │     ├── IOException
	 *              │     └── java.sql.SQLException
	 *              │
	 *              └── java.lang.RuntimeException     (Unchecked Exceptions, not checked at compile time)
	 *                    ├── ArithmeticException
	 *                    ├── NullPointerException
	 *                    ├── ArrayIndexOutOfBoundsException
	 *                    └── NumberFormatException
	 */

	public static void main(String[] args) {

		// Error example
		try {
			throw new StackOverflowError("demo error");
		} catch (Error e) {
			System.out.println("Caught an Error: " + e);
		}

		// Checked exception example
		try {
			throw new IOException("demo checked exception");
		} catch (IOException e) {
			System.out.println("Caught a checked Exception: " + e);
		}

		// Unchecked exception example (RuntimeException)
		try {
			int[] arr = new int[3];
			System.out.println(arr[5]); // ArrayIndexOutOfBoundsException, a RuntimeException
		} catch (RuntimeException e) {
			System.out.println("Caught an unchecked Exception (RuntimeException): " + e);
		}
	}
}
