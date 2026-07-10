package Boolean;

import java.util.Scanner;

public class Boolean18 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
       int a= scanner.nextInt();
       int b= scanner.nextInt();
       int c= scanner.nextInt();
       boolean result=(a==b||b==c||a==c);
        System.out.println(result);

    }
}
