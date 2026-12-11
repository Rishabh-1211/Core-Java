import java.util.Scanner;

public class BookPrice {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Constant for GST
        final double GST_RATE = 0.05;

        // Input
        System.out.print("Enter book title       : ");
        String title = sc.nextLine();

        System.out.print("Enter price (Rs.)      : ");
        double price = sc.nextDouble();

        System.out.print("Enter copies available : ");
        int copies = sc.nextInt();

        // Calculations
        double gst = price * GST_RATE;
        double priceWithGst = price + gst;
        double stockValue = priceWithGst * copies;

        // Output
        System.out.println("\nBOOK PRICE");

        System.out.println("Title          : " + title);
        System.out.printf("GST (5%%)       : Rs. %.2f%n", gst);
        System.out.printf("Price with GST : Rs. %.2f%n", priceWithGst);
        System.out.printf("Stock value    : Rs. %.2f%n", stockValue);

        sc.close();
    }
}