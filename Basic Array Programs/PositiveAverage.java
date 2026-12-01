public class PositiveAverage {
    public static void main(String[] args) {
        int[] a = {10, -5, 20, -2, 30};

        int sum = 0;
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0) {
                sum = sum + a[i];
                count++;
            }
        }

        if (count > 0)
            System.out.println("Average: " + (sum / (double) count));
        else
            System.out.println("No positive numbers");
    }
}