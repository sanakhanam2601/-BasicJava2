public class DuplicateElements {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 20, 40, 10};

        System.out.print("Duplicates: ");

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    System.out.print(a[i] + " ");
                    break;
                }
            }
        }
    }
}