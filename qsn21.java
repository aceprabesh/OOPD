package week4;

import java.io.FileWriter;
import java.io.IOException;

public class qsn21 {

	public static void main(String[] args) {
		FileWriter writer = null;

		try {
			writer = new FileWriter("output.txt");
			writer.write("Writing some data to the file...");
			System.out.println("Data written successfully.");

			// simulate a problem happening after the write
			int result = 10 / 0;

		} catch (IOException e) {
			System.out.println("File error: " + e.getMessage());
		} catch (ArithmeticException e) {
			System.out.println("Something went wrong after writing: " + e.getMessage());
		} finally {
			// finally is the right place to close resources - it runs whether or not
			// an exception happened, so the file never stays open accidentally
			if (writer != null) {
				try {
					writer.close();
					System.out.println("File closed safely in the finally block.");
				} catch (IOException e) {
					System.out.println("Error while closing the file: " + e.getMessage());
				}
			}
		}
	}
}
