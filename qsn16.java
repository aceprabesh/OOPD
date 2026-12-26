package week4;

public class qsn16 {

	public static void process() {
		try {
			int result = 10 / 0;
			System.out.println(result);
		} catch (ArithmeticException e) {
			System.out.println("process(): caught the exception, logging it, then rethrowing it.");
			throw e; // rethrowing the same exception to the caller
		}
	}

	public static void main(String[] args) {
		try {
			process();
		} catch (ArithmeticException e) {
			System.out.println("main(): caught the rethrown exception - " + e.getMessage());
		}
	}
}
