package week4;

import java.util.Scanner;

public class qsn9 {

	public static void validateAge(int age) {
		if (age < 0 || age > 150) {
			// manually throwing an exception using "throw"
			throw new IllegalArgumentException("Invalid age entered: " + age);
		}
		System.out.println("Age accepted: " + age);
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter your age: ");
		int age = sc.nextInt();

		try {
			validateAge(age);
		} catch (IllegalArgumentException e) {
			System.out.println("Caught exception: " + e.getMessage());
		}

		sc.close();
	}
}
