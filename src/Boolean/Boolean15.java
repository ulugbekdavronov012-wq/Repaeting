package Boolean;

import java.util.Scanner;

public class Boolean15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("A ni kirit: ");
        int a = scanner.nextInt();

        System.out.print("B ni kirit: ");
        int b = scanner.nextInt();

        System.out.print("C ni kirit: ");
        int c = scanner.nextInt();
        boolean result = (a >= 0 && b >= 0 && c < 0) || (a >= 0 && b < 0 && c >= 0) || (a < 0 && b >= 0 && c >= 0);
        System.out.println(result);
    }
}
