package week4;

public class qsn4 {

	public static void main(String[] args) {
		int[] numbers = { 1, 2, 3 };
		String text = null;

		// change this to 0, 1, or 2 to trigger a different exception each time
		int choice = 0;

		try {
			if (choice == 0) {
				int result = 10 / 0; // ArithmeticException
				System.out.println(result);
			} else if (choice == 1) {
				System.out.println(numbers[10]); // ArrayIndexOutOfBoundsException
			} else {
				System.out.println(text.length()); // NullPointerException
			}
		} catch (ArithmeticException e) {
			System.out.println("Caught ArithmeticException: " + e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
		} catch (NullPointerException e) {
			System.out.println("Caught NullPointerException: " + e.getMessage());
		}

		System.out.println("Program continues normally after handling the exception.");
	}
}
