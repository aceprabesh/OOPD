package week4;

import java.util.Scanner;

public class qsn18 {

	public static void checkAge(int age) throws InvalidAgeException {
		if (age < 18) {
			throw new InvalidAgeException("Age " + age + " is below the required minimum of 18.");
		}
		System.out.println("Age " + age + " is valid - access granted.");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter your age: ");
		int age = sc.nextInt();

		try {
			checkAge(age);
		} catch (InvalidAgeException e) {
			System.out.println("Caught InvalidAgeException: " + e.getMessage());
		}

		sc.close();
	}
}
