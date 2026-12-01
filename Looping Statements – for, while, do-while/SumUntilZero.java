import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int n;

        do {
            System.out.print("Enter number: ");
            n = sc.nextInt();
            sum = sum + n;
        } while (n != 0);

        System.out.println("Sum: " + sum);
    }
}