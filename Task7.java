package Workshop4;
import java.util.Scanner;

public class Task7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
		 String s = null;
		 int[] num = {1,2,3,4};
		 System.out.println("Enter first number:");
		 int num1 = sc.nextInt();
		 System.out.println("Enter second number:");
		 int num2 = sc.nextInt();
		 System.out.println(num1);
		 System.out.println(num2);
		 try {
			 System.out.println(num1/num2);
			 System.out.println(num[4]);
		 }catch(ArithmeticException e) {
			 System.out.println("Arithmetic" + e);
		 }catch(NullPointerException e) {
			 System.out.println(e);
		 }catch(Exception e) {
			 System.out.println(e);
		 }
		 System.out.println("Hello");

	}

}
