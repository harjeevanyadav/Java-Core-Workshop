// find if a number is even or odd using condition operator
import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Use conditional operator to check even/odd
        String result = (num % 2 == 0) ? "Even" : "Odd";

        // Print result
        System.out.println(num + " is " + result);

        sc.close();
    }
}
