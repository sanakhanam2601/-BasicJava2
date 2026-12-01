import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter years of experience: ");
        int years = sc.nextInt();

        double bonus;

        if (years >= 5)
            bonus = salary * 10 / 100;
        else if (years >= 2)
            bonus = salary * 5 / 100;
        else
            bonus = 0;

        System.out.println("Bonus: " + bonus);
        System.out.println("Total salary: " + (salary + bonus));
    }
}