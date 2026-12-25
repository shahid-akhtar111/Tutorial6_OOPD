package Workshop4;

public class Task16 {
	// Method that generates an exception
	static void divide() {
		try {
			int result = 10 / 0;
		} catch (ArithmeticException e) {
			System.out.println("Exception caught in divide method");
			// Rethrowing the same exception
			throw e;
		}
	}

	public static void main(String[] args) {
		try {
			divide();
		} catch (ArithmeticException e) {
			System.out.println("Exception handled in main method");
			System.out.println("Error: " + e);
		}
	}
}
