//WAP to find the absolute value of a number using the ternery operator.
import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Find absolute value using ternary operator
        int abs = (num >= 0) ? num : -num;

        // Print result
        System.out.println("Absolute value of " + num + " is: " + abs);

        sc.close();
    }
}
