package ExceptionHandling;

import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Demo6 {

    static void fun(){

        System.out.println("Start fun");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value for x");
        int x = sc.nextInt();

        System.out.println("Enter value for y");
        int y = sc.nextInt();


        try{
            System.out.println(x/y);
        }catch (ArithmeticException e){
            System.out.println("Enter value for y again");
            y = sc.nextInt();

            try {
                System.out.println(x / y);
            }catch (RuntimeException er) {

                System.out.println("Why give value y again ");
            }
            }
        System.out.println("End fun");
    }

    public static void main(String[] args) {

        System.out.println("Start Main");
        fun();
        System.out.println("End Main");
    }
}
