// Give three integer a,b,c return the median of them using conditional/ternary experssion only.
import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        System.out.print("Enter third number (c): ");
        int c = sc.nextInt();

        // Find median using nested ternary operator
        int median = (a > b) ? (a < c ? a : (b > c ? b : c)) : (b < c ? b : (a > c ? a : c));

        // Print result
        System.out.println("Median of " + a + ", " + b + ", " + c + " is: " + median);

        sc.close();
    }
}
