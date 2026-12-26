package week4;

public class qsn24 {

	public static int[] values = { 10, 20, 30 };

	public static void processWithoutHandling(int index) {
		// no exception handling here - if index is bad, the whole program crashes
		System.out.println("Value: " + values[index]);
	}

	public static void processWithHandling(int index) {
		// with exception handling, a bad index is just reported, and the program keeps running
		try {
			System.out.println("Value: " + values[index]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid index " + index + ", skipping it and moving on.");
		}
	}

	public static void main(String[] args) {
		int[] indexesToTry = { 0, 1, 5, 2 }; // 5 is out of bounds

		System.out.println("---- With exception handling ----");
		for (int index : indexesToTry) {
			processWithHandling(index);
		}
		System.out.println("Finished processing ALL indexes, because the bad one was handled gracefully.\n");

		System.out.println("---- Without exception handling ----");
		System.out.println("(uncomment the line below to see the program crash on the bad index instead)");
		// processWithoutHandling(5); // this would throw an uncaught exception and stop the whole program
	}
}
