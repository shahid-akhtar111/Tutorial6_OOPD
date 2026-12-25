package Workshop4;

import java.io.*;

public class Task15 {
	// Method 1
	static void method1() throws IOException {

		System.out.println("Inside method1");
		FileReader file = new FileReader("data.txt");
		file.close();
	}
	// Method 2
	static void method2() throws IOException {

		System.out.println("Inside method2");
		// Calling method1
		method1();
	}

	public static void main(String[] args) {
		try {
			System.out.println("Inside main method");
			// Calling method2
			method2();
		} catch (IOException e) {
			System.out.println("Exception handled in main method");
		}
	}
}
