package week4;

public class qsn7 {

	public static void main(String[] args) {
		String[] inputs = { "10", "abc", "0" };

		for (String input : inputs) {
			try {
				int number = Integer.parseInt(input); // can throw NumberFormatException
				int result = 100 / number; // can throw ArithmeticException
				System.out.println("100 / " + number + " = " + result);
			} catch (NumberFormatException e) {
				System.out.println("'" + input + "' is not a valid number: " + e.getMessage());
			} catch (ArithmeticException e) {
				System.out.println("Cannot divide by zero for input '" + input + "': " + e.getMessage());
			}
		}
	}
}
