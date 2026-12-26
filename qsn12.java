package week4;

public class qsn12 {

	public static int testReturn() {
		try {
			System.out.println("Try block running.");
			return 1; // even though we return here...
		} catch (Exception e) {
			System.out.println("Catch block running.");
			return 2;
		} finally {
			// ...finally still runs before the method actually returns
			System.out.println("Finally block running - executes even though 'return' was used.");
		}
	}

	public static void main(String[] args) {
		int value = testReturn();
		System.out.println("Returned value: " + value);
	}
}
