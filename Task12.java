package Workshop4;

public class Task12 {
	
	static int method1() {
		try {
			System.out.println("Inside try block");
			return 10;
		}
		finally {
			System.out.println("Finally executed in method 1.");
		}
	}
	static int method2() {
		try {
			int a = 10 / 0;
			return 20;
		}catch(ArithmeticException e) {
			System.out.println("Inside catch block.");
			return 30;
		}
		finally {
			System.out.println("Finally executed in method 2.");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Return value:" + method1());
		System.out.println();
		System.out.println("Return value:" + method2());

	}
}

