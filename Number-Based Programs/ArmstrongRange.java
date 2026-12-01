public class ArmstrongRange {
    public static void main(String[] args) {
        for (int n = 1; n <= 1000; n++) {
            int temp = n;
            int sum = 0;
            int digits = 0;

            while (temp != 0) {
                digits++;
                temp = temp / 10;
            }

            temp = n;

            while (temp != 0) {
                int digit = temp % 10;
                int power = 1;

                for (int i = 1; i <= digits; i++)
                    power = power * digit;

                sum = sum + power;
                temp = temp / 10;
            }

            if (sum == n)
                System.out.print(n + " ");
        }
    }
}