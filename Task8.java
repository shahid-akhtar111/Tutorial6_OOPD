package Workshop4;

public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 try {
	            System.out.println("Outer try block");

	            try {
	                // Inner try block
	                int a = 10 / 0;
	            }
	            catch (ArithmeticException e) {
	                System.out.println("Inner catch: Cannot divide by zero");
	            }

	            // Outer try block continues
	            int arr[] = {10, 20, 30};
	            System.out.println(arr[5]);
	        }
	        catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Outer catch: Invalid array index");
	        }
	}
}
