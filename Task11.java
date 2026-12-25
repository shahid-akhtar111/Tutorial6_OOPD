package Workshop4;

public class Task11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a = 10, b = 2;
			int result = a / b;
			System.out.println("Result:" + result);
		}catch(ArithmeticException e) {
			System.out.println("Cannot divide by zero.");
		}
		finally {
			System.out.println("Finally block is executed.");
		}
	}
}
