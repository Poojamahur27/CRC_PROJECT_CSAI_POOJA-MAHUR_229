import java.util.Scanner;

public class SmartBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] items = {"Tea", "Coffee", "Burger", "Pizza", "Sandwich"};
        int[] prices = {10, 20, 50, 100, 40};

        int choice;
        int quantity;
        int total = 0;

        System.out.println("------ CAFE MENU ------");
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i] + " - Rs " + prices[i]);
        }

        System.out.println("-----------------------");

        char more;

        do {
            System.out.print("Enter item number: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= items.length) {
                System.out.print("Enter quantity: ");
                quantity = sc.nextInt();

                int cost = prices[choice - 1] * quantity;
                total = total + cost;

                System.out.println("Added: " + items[choice - 1] + " x " + quantity);
            } else {
                System.out.println("Invalid item number");
            }

            System.out.print("Do you want to add more items? (y/n): ");
            more = sc.next().charAt(0);

        } while (more == 'y' || more == 'Y');

        double gst = (5 * total) / 100.0;
        double finalAmount = total + gst;

        System.out.println("\n------ BILL ------");
        System.out.println("Total: Rs " + total);
        System.out.println("GST (5%): Rs " + gst);
        System.out.println("Final Amount: Rs " + finalAmount);
        System.out.println("------------------");

        sc.close();
    }
}