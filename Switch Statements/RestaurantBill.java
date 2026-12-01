import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Pizza - Rs. 200");
        System.out.println("2. Burger - Rs. 100");
        System.out.println("3. Sandwich - Rs. 80");
        System.out.println("4. Biryani - Rs. 150");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Bill: " + (200 * quantity));
                break;
            case 2:
                System.out.println("Bill: " + (100 * quantity));
                break;
            case 3:
                System.out.println("Bill: " + (80 * quantity));
                break;
            case 4:
                System.out.println("Bill: " + (150 * quantity));
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}