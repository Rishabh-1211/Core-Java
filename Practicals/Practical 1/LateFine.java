import java.util.Scanner;

public class LateFine {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Constant for fine per day
        final double FINE_PER_DAY = 2.0;

        // Input
        System.out.print("Enter days late : ");
        int lateDays = sc.nextInt();

        // Calculate fine
        double fine = lateDays * FINE_PER_DAY;

        // Calculate weeks and remaining days
        int weeks = lateDays / 7;
        int days = lateDays % 7;

        // Output
        System.out.println("\n--- LATE FINE ---");

        System.out.println("Late by : " + weeks +
                           " week(s) and " + days + " day(s)");

        System.out.printf("Fine    : Rs. %.2f%n", fine);

        // Operator precedence
        System.out.println("2 + 3 * 4   = " + (2 + 3 * 4));

        System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4));

        sc.close();
    }
}
