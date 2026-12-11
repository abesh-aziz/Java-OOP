package AISlop;
//Abesh Aziz. 252-35-188
import java.util.Scanner;

public class KioskApp {
    public static void main(String[] args) {
        System.out.println("Abesh Aziz. 252-35-188");
        Scanner sc = new Scanner(System.in);
        LibraryKiosk kiosk = new LibraryKiosk();

        int n = sc.nextInt();
        int processed = 0;
        int successful = 0;

        for (int i = 1; i <= n; i++) {
            String bookInput = sc.next();
            String daysInput = sc.next();

            try {
                int bookNo = Integer.parseInt(bookInput);
                int days = Integer.parseInt(daysInput);

                String result = kiosk.borrowBook(bookNo, days);
                System.out.println("Request " + i + ": " + result);
                successful++;
            } catch (NumberFormatException e) {
                System.out.println("Request " + i + ": Book number and days must be whole numbers.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Request " + i + ": No book with number " + bookInput + ".");
            } catch (BookUnavailableException e) {
                System.out.println("Request " + i + ": " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Request " + i + ": " + e.getMessage());
            } finally {
                processed++;
            }
        }

        System.out.println("Requests processed: " + processed + ", successful: " + successful);
        sc.close();
    }
}
