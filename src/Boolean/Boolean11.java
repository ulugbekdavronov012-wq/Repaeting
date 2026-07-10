package Boolean;

import java.util.Scanner;

public class Boolean11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("A sonini krit");
        int a = scanner.nextInt();

        System.out.println("B snini krit");
        int b = scanner.nextInt();

        boolean result = (a % 2 != 0 && b % 2 != 0) ||
                (a % 2 == 0 && b % 2 == 0);
        System.out.println(result);
    }
}
