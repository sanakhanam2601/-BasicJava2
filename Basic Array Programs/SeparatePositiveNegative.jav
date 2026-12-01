public class SeparatePositiveNegative {
    public static void main(String[] args) {
        int[] a = {10, -5, 20, -15, 30, -10};

        System.out.print("Positive numbers: ");

        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0)
                System.out.print(a[i] + " ");
        }

        System.out.print("\nNegative numbers: ");

        for (int i = 0; i < a.length; i++) {
            if (a[i] < 0)
                System.out.print(a[i] + " ");
        }
    }
}