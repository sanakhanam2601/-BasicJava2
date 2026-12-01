import java.util.Scanner;

public class ReverseMultiples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--)
            System.out.print((num * i) + " ");
    }
}