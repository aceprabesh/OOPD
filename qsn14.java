package week4;

public class qsn14 {

	public static void main(String[] args) {
		int[] numbers = { 1, 2, 3 };

		// change this to switch which exception gets thrown
		int choice = 1;

		try {
			if (choice == 0) {
				int result = 10 / 0; // ArithmeticException
				System.out.println(result);
			} else {
				System.out.println(numbers[10]); // ArrayIndexOutOfBoundsException
			}
		} catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
			// multi-catch: one block handles either exception type
			System.out.println("Caught an exception with multi-catch: " + e);
		}

		System.out.println("Program continues normally.");
	}
}
