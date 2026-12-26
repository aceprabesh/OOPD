package week4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class qsn13 {

	public static void main(String[] args) {
		String filename = "sample.txt";

		// create a small sample file first, so this program can run on its own
		try (FileWriter writer = new FileWriter(filename)) {
			writer.write("Hello from try-with-resources!\nThis is line two.");
		} catch (IOException e) {
			System.out.println("Could not create sample file: " + e.getMessage());
		}

		// try-with-resources: BufferedReader implements AutoCloseable,
		// so Java automatically closes it when the try block ends, even if an exception occurs
		try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
			String line;
			while ((line = reader.readLine()) != null) {
				System.out.println(line);
			}
		} catch (IOException e) {
			System.out.println("Error reading file: " + e.getMessage());
		}

		System.out.println("File was read and closed automatically - no need to call reader.close() manually.");
	}
}
