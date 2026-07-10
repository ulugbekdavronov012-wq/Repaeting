package Boolean;

import java.util.Scanner;

public class Boolean10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("A sonni kirit: ");
        int a = scanner.nextInt();
        System.out.print("B sonni kirit: ");
        int b = scanner.nextInt();

        boolean result = (a % 2 != 0 && b % 2 == 0) ||
                (a % 2 == 0 && b % 2 != 0);

        System.out.println(result);
    }
}
