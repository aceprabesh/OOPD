package week4;

import java.io.FileReader;
import java.io.IOException;

public class qsn5 {

	public static void main(String[] args) {

		// ---- Checked exception ----
		// Checked exceptions are checked by the compiler at compile time.
		// You MUST either catch them or declare them with "throws".
		try {
			FileReader reader = new FileReader("this_file_does_not_exist.txt");
			reader.close();
		} catch (IOException e) {
			System.out.println("Caught a checked exception (IOException): " + e.getMessage());
		}

		// ---- Unchecked exception ----
		// Unchecked exceptions (RuntimeException and its subclasses) are NOT checked
		// at compile time - the compiler doesn't force you to catch or declare them.
		try {
			int[] numbers = new int[3];
			System.out.println(numbers[10]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Caught an unchecked exception (ArrayIndexOutOfBoundsException): " + e.getMessage());
		}

		System.out.println("\nChecked exceptions are enforced by the compiler; unchecked ones are not.");
	}
}
