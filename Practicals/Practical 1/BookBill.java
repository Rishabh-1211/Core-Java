
import java.util.Scanner;

public class BookBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Constants
        final double GST_RATE = 0.05;
        final double FINE_PER_DAY = 2.0;

        // Input
        System.out.print("Enter book title                   : ");
        String title = sc.nextLine();

        System.out.print("Enter price (Rs.)                  : ");
        double price = sc.nextDouble();

        System.out.print("Enter days late (0 if none)        : ");
        int lateDays = sc.nextInt();

        System.out.print("Member type (S=Student, F=Faculty) : ");
        char type = sc.next().toUpperCase().charAt(0);

        // Calculate GST
        double gst = price * GST_RATE;

        // Calculate price with GST
        double priceWithGst = price + gst;

        // Calculate discount
        double discountPercent = (type == 'F') ? 20 : 10;

        double discount = priceWithGst * discountPercent / 100;

        // Calculate late fine
        double fine = lateDays * FINE_PER_DAY;

        // Calculate total due
        double totalDue = priceWithGst - discount + fine;

        // Type casting: Convert into rupees and paise
        long totalPaise = Math.round(totalDue * 100);

        int rupees = (int) (totalPaise / 100);
        int paise = (int) (totalPaise % 100);

        // Output
        System.out.println("\n===== BOOK BILL =====");

        System.out.println("Title      : " + title.toUpperCase());

        System.out.printf("Price      : Rs. %.2f%n", price);

        System.out.printf("GST (5%%)   : Rs. %.2f%n", gst);

        System.out.printf("Discount   : Rs. %.2f%n", discount);

        System.out.printf("Late fine  : Rs. %.2f%n", fine);

        System.out.printf("Total due  : Rs. %.2f%n", totalDue);

        System.out.println("In words   : Rs. " +
                           rupees + " rupees and " + paise + " paise");

        sc.close();
    }
}
