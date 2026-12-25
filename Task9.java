package Workshop4;
import java.util.Scanner;
public class Task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

		 System.out.print("Enter your age: ");
	        int age = sc.nextInt();
	        try {
	            if (age < 18) {
	                throw new ArithmeticException("You are not eligible to vote");
	            }

	            System.out.println("You are eligible to vote");
	        }
	        catch (ArithmeticException e) {
	            System.out.println(e.getMessage());
	        }

	        sc.close();

	}

}
