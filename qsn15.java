package week4;

public class qsn15 {

	// methodA calls methodB, methodB calls methodC
	// methodC throws, but doesn't catch it - it propagates up to methodB, then to methodA

	public static void methodC() throws ArithmeticException {
		System.out.println("methodC: about to divide by zero.");
		int result = 10 / 0;
		System.out.println(result);
	}

	public static void methodB() throws ArithmeticException {
		System.out.println("methodB: calling methodC.");
		methodC(); // not caught here, so it propagates further up
	}

	public static void methodA() {
		try {
			System.out.println("methodA: calling methodB.");
			methodB();
		} catch (ArithmeticException e) {
			System.out.println("methodA: finally caught the exception that propagated from methodC - " + e.getMessage());
		}
	}

	public static void main(String[] args) {
		methodA();
	}
}
