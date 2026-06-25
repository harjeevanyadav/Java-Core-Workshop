//Given two integers return the larger one use conditional operator
import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        // Find larger using conditional operator
        int larger = (a > b) ? a : b;

        // Print result
        System.out.println("The larger number is: " + larger);

        sc.close();
    }
}
