import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int temp = n;
        int sum = 0;

        while (temp != 0) {
            sum = sum + temp % 10;
            temp = temp / 10;
        }

        if (sum != 0 && n % sum == 0)
            System.out.println("Harshad number");
        else
            System.out.println("Not a Harshad number");
    }
}