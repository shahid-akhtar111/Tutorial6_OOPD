package Workshop4;
import java.io.*;

public class Task10 {

    // Method using throws keyword
    static void readFile() throws IOException {

        FileReader file = new FileReader("data.txt");

        System.out.println("File opened successfully");

        file.close();
    }

    public static void main(String[] args) {

        try {
            // Calling the method
            readFile();
        }
        catch (IOException e) {
            System.out.println("Exception handled in main method");
        }
    }
}
