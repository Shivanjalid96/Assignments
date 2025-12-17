package ExceptionHandling;

import java.util.Scanner;

public class InputMisMatchDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter X value");  // give  not int value give char,String
        int x = sc.nextInt();

        System.out.println("Enter Y value");
        int y = sc.nextInt();

        System.out.println(x/y);

        System.out.println("End code");
    }
}
