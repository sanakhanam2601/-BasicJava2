import java.util.Scanner;

public class CubeVolume {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side: ");
        int side = sc.nextInt();

        int volume = side * side * side;

        System.out.println("Volume: " + volume);
    }
}