package Boolean;

import java.util.Scanner;

public class Boolean16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" son kirit; ");
        int son = scanner.nextInt();
        boolean result = (son < 99 && son % 2 == 0);
        System.out.println(result);
    }
}