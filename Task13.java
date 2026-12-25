package Workshop4;
import java.io.*;

public class Task13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
			String line;
			
			while((line = br.readLine()) != null) {
				System.out.println(line);
			}
		}catch(IOException e) {
			System.out.println("Error reading file.");
		}
	}
}
