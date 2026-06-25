//Given an integer ,print "positve","negative" and "zero" using nested ternery 
import java.util.*;

public class Q9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        // Nested ternary operator
        String result = (num > 0) ? "positive" : (num < 0 ? "negative" : "zero");

        // Print result
        System.out.println(num + " is " + result);

        sc.close();
    }
}
