import java.util.Scanner;

public class DuckNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        String n = sc.next();

        if (n.charAt(0) == '0') {
            System.out.println("Not a Duck number");
        } else if (n.contains("0")) {
            System.out.println("Duck number");
        } else {
            System.out.println("Not a Duck number");
        }
    }
}