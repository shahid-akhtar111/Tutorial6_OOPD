package Workshop4;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Java Exception Hierachy.");
		try {
			int result = 10 / 0;
		}catch(ArithmeticException e) {
			System.out.println("Exception:" +e);
		}
	}
}
