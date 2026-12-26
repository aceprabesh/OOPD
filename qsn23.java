package week4;

public class qsn23 {

	// custom checked exception #1
	public static class InvalidUsernameException extends Exception {
		public InvalidUsernameException(String message) {
			super(message);
		}
	}

	// custom checked exception #2
	public static class WeakPasswordException extends Exception {
		public WeakPasswordException(String message) {
			super(message);
		}
	}

	public static void register(String username, String password)
			throws InvalidUsernameException, WeakPasswordException {
		if (username.length() < 4) {
			throw new InvalidUsernameException("Username must be at least 4 characters: " + username);
		}
		if (password.length() < 8) {
			throw new WeakPasswordException("Password must be at least 8 characters.");
		}
		System.out.println("Registration successful for user: " + username);
	}

	public static void main(String[] args) {
		try {
			register("ab", "weak");
		} catch (InvalidUsernameException | WeakPasswordException e) {
			System.out.println("Registration failed (1): " + e.getMessage());
		}

		try {
			register("prabesh", "mypassword123");
		} catch (InvalidUsernameException | WeakPasswordException e) {
			System.out.println("Registration failed (2): " + e.getMessage());
		}
	}
}
