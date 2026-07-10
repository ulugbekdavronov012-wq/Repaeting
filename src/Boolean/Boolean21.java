package Boolean;

import java.util.Scanner;

public class Boolean21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int son = scanner.nextInt();
        int a = son / 100;
        int b = son / 10 % 10;
        int c = son % 10;

        boolean result = (a < b && b < c);
        System.out.println(result);
    }
}
