package week4;

import java.util.Scanner;

public class qsn6 {

	public static void checkNumber(int number) throws NegativeNumberException {
		if (number < 0) {
			throw new NegativeNumberException("Number cannot be negative: " + number);
		}
		System.out.println("You entered a valid (non-negative) number: " + number);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter an integer: ");
		int number = sc.nextInt();

		try {
			checkNumber(number);
		} catch (NegativeNumberException e) {
			System.out.println("Caught custom exception: " + e.getMessage());
		}

		sc.close();
	}
}
