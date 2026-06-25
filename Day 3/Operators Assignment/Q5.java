import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter first number (a): ");
        int a = sc.nextInt();

        System.out.print("Enter second number (b): ");
        int b = sc.nextInt();

        // Swap using + and -
        a = a + b;  // step 1
        b = a - b;  // step 2
        a = a - b;  // step 3

        // Print result
        System.out.println("After swapping:");
        
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        sc.close();
    }
}
