package week4;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class qsn22 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a filename to read: ");
		String filename = sc.nextLine();

		try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line);
			}
		} catch (FileNotFoundException e) {
			System.out.println("That file does not exist: " + filename);
		} catch (IOException e) {
			System.out.println("Something went wrong while reading the file: " + e.getMessage());
		}

		sc.close();
	}
}
