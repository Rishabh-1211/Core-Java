
import java.util.Scanner;

public class MemberDiscount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Constant for GST
        final double GST_RATE = 0.05;

        // Input
        System.out.print("Enter price (Rs.)                   : ");
        double price = sc.nextDouble();

        System.out.print("Enter copies available              : ");
        int copies = sc.nextInt();

        System.out.print("Enter days late (0 if none)         : ");
        int lateDays = sc.nextInt();

        System.out.print("Member type (S=Student, F=Faculty)  : ");
        char type = sc.next().toUpperCase().charAt(0);

        // Calculate price with GST
        double priceWithGst = price + (price * GST_RATE);

        // Ternary operator for discount
        double discountPercent = (type == 'F') ? 20 : 10;

        double discount = priceWithGst * discountPercent / 100;

        double payable = priceWithGst - discount;

        // Logical and relational operators
        boolean canIssue = (copies > 0 && lateDays == 0);

        // Output
        System.out.println("\n--- DISCOUNT AND ELIGIBILITY ---");

        System.out.printf("Discount (%.0f%%)  : Rs. %.2f%n",
                          discountPercent, discount);

        System.out.printf("Payable amount  : Rs. %.2f%n", payable);

        System.out.println("Can issue book? : " + canIssue);

        sc.close();
    }
}
