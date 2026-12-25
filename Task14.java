package Workshop4;
import java.util.Scanner;

public class Task14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int arr[] = {10, 20 ,30};
		System.out.println("Enter choice (1 or 2):");
		int choice = sc.nextInt();
		
		try {
			if(choice == 1) {
				int result = 10/0;
				System.out.println(result);
			}else {
				System.out.println(arr[5]);
			}
		}catch(ArithmeticException | ArrayIndexOutOfBoundsException e) {
			System.out.println("Exception occured: " +e);
		}
		sc.close();
	}

}