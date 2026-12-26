package week4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class qsn19 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int number = 0;
		boolean validInput = false;

		while (!validInput) {
			try {
				System.out.print("Enter a whole number: ");
				number = sc.nextInt();
				validInput = true;
			} catch (InputMismatchException e) {
				System.out.println("That wasn't a valid whole number, please try again.");
				sc.next(); // clear the bad input so we don't loop forever on the same token
			}
		}

		System.out.println("Thanks! You entered: " + number);
		sc.close();
	}
}
