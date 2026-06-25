//print the no. of weeks and remaing days from total no. of days.
import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter total number of days: ");
        int totalDays = sc.nextInt();

        // Calculate weeks and remaining days
        int weeks = totalDays / 7;
        int days = totalDays % 7;

        // Print result
        System.out.println(totalDays + " days = " + weeks + " weeks and " + days + " days");

        sc.close();
    }
}




