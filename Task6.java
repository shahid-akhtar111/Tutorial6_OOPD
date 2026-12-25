package Workshop4;
import java.util.Scanner;

// Custom Exception
class NegativeNumberException extends Exception {

    NegativeNumberException(String message) {
        super(message);
    }
}

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        try {
            if (num < 0) {
                throw new NegativeNumberException("Negative numbers are not allowed!");
            }
            System.out.println("Number: " + num);
        }
        catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
