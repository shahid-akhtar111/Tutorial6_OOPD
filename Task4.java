package Workshop4;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a = 10/0;
			
			int arr[] = {10, 20, 30};
			System.out.println(arr[5]);
			
			String name = null;
			System.out.println(name.length());
		}catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception occured.");
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index Out Of Bounds Exception Occured.");
		}catch(NullPointerException e) {
			System.out.println("Null poiinter exception occured.");
		}
	}
}
