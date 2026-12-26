package week4;

// A custom CHECKED exception - extends Exception, not RuntimeException.
// Any method that can throw this MUST declare it with "throws", or the code won't compile.
public class InsufficientFundsException extends Exception {
	public InsufficientFundsException(String message) {
		super(message);
	}
}
