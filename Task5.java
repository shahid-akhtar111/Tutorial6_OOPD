package Workshop4;
import java.io.IOException;
import java.io.FileReader;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
        try {
            FileReader file = new FileReader("data.txt");
            System.out.println("File opened successfully");
            file.close();
        }
        catch (IOException e) {
            System.out.println("Checked Exception: File not found");
        }
        
        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: Cannot divide by zero");
        }
	}
}
