package Workshop4;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a = 10, b = 0;
			int c = a / b;
			System.out.println("Result:" + c);
		}catch(ArithmeticException e) {
			System.out.println("Error:Cannot divisible by 0.");
		}
	}

}
