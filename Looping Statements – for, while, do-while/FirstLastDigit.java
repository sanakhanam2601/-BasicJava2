import java.util.Scanner;

public class FirstLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        n = Math.abs(n);
        int last = n % 10;

        while (n >= 10) {
            n = n / 10;
        }

        int first = n;

        System.out.println("First digit: " + first);
        System.out.println("Last digit: " + last);
    }
}