package week4;

public class qsn17 {

	// a custom UNCHECKED exception, for comparison - extends RuntimeException
	public static class NegativeBalanceException extends RuntimeException {
		public NegativeBalanceException(String message) {
			super(message);
		}
	}

	// this method has a custom CHECKED exception, so it MUST declare "throws"
	public static void withdraw(double balance, double amount) throws InsufficientFundsException {
		if (amount > balance) {
			throw new InsufficientFundsException("Cannot withdraw " + amount + ", balance is only " + balance);
		}
		System.out.println("Withdrew " + amount + " successfully.");
	}

	// this method has a custom UNCHECKED exception, so "throws" is optional
	public static void setBalance(double balance) {
		if (balance < 0) {
			throw new NegativeBalanceException("Balance cannot be negative: " + balance);
		}
		System.out.println("Balance set to: " + balance);
	}

	public static void main(String[] args) {
		try {
			withdraw(100, 500); // compiler FORCES us to handle this, since it's checked
		} catch (InsufficientFundsException e) {
			System.out.println("Caught custom checked exception: " + e.getMessage());
		}

		try {
			setBalance(-50); // compiler does NOT force us to catch this, since it's unchecked
		} catch (NegativeBalanceException e) {
			System.out.println("Caught custom unchecked exception: " + e.getMessage());
		}

		System.out.println("\nChecked exceptions (extends Exception) must be declared/caught. Unchecked ones (extends RuntimeException) don't have to be.");
	}
}
