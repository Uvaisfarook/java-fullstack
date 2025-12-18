import java.util.Scanner;

public class Tables {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int table = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " x " + table + " = " + (i * table));
        }
        sc.close();
    }
}
import java.util.Scanner;

public class Tables {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int table = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " x " + table + " = " + (i * table));
        }
    }
}