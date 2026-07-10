package Boolean;

import java.util.Scanner;

public class Boolean20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int first = n / 100;
        int second = (n / 10) % 10;
        int third = n % 10;
        boolean result = (first != second && second != third && third != first);
        System.out.println(result);
    }
}
//129