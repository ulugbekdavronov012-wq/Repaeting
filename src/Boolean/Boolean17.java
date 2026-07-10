package Boolean;

import java.util.Scanner;

public class Boolean17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Musbat butun son kirit: ");
        double son = scanner.nextDouble();
        boolean result = (son <= 999 && son % 2 == 1);
        System.out.println(result);
    }
}
