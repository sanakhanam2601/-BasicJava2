import java.util.Scanner;

public class NthPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int count = 0;
        int number = 2;

        while (count < n) {
            int prime = 1;

            for (int i = 2; i <= number / 2; i++) {
                if (number % i == 0) {
                    prime = 0;
                    break;
                }
            }

            if (prime == 1) {
                count++;

                if (count == n)
                    System.out.println("Prime number: " + number);
            }

            number++;
        }
    }
}