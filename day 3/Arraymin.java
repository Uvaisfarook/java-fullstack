import java.util.Scanner;

public class Arraymin {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = sc.nextInt();

        int[] a = new int[size];

        // user input
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        // print even numbers
        for (int i = 0; i < size; i++) {
            if (a[i] % 2 == 0) {
                System.out.println(a[i]);
            }
        }
    }
}