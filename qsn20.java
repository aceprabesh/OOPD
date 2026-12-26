package week4;

public class qsn20 {

	public static void readConfig() throws Exception {
		try {
			int result = 10 / 0; // the real, low-level cause
		} catch (ArithmeticException cause) {
			// wrap the low-level cause inside a higher-level, more meaningful exception
			throw new Exception("Failed to read configuration", cause);
		}
	}

	public static void main(String[] args) {
		try {
			readConfig();
		} catch (Exception e) {
			System.out.println("Caught exception: " + e.getMessage());
			System.out.println("Underlying cause: " + e.getCause());
		}
	}
}
