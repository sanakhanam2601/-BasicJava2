import java.util.Scanner;

public class TemperatureSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();

        switch (choice) {
            case 1:
                System.out.println("Fahrenheit: " + (temp * 9 / 5 + 32));
                break;
            case 2:
                System.out.println("Celsius: " + ((temp - 32) * 5 / 9));
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}