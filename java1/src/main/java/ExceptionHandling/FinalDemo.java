package ExceptionHandling;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import  java.io.*;

public class FinalDemo {

    public static void main(String[] args)throws IOException {


        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int x = 0;
        int y = 0;


        System.out.println("Enter value for x and y");

        try {

            x = Integer.parseInt(br.readLine());
            y = Integer.parseInt(br.readLine());
            System.out.println(x / y);

        } catch (IOException ie) {

            System.out.println("Connection closed");
        } catch (NumberFormatException nfe) {

            System.out.println("Wrong Input");

        } catch (ArithmeticException ae) {

            System.out.println("Please enter y value again");
            y = Integer.parseInt(br.readLine());
            System.out.println(x / y);
        }
        System.out.println("End code");
    }
}
//  output 1:
//Enter value for x and y
//shiv
//Wrong Input
//End code



//output 2 : 10
//          5
//          2
//          End code



//   o/p 3 :
//      Enter value for x and y
//10
//0
//Please enter y value again
//0
//Exception in thread "main" java.lang.ArithmeticException: / by zero
//	at ExceptionHandling.FinalDemo.main(FinalDemo.java:37)



//
//   o/p 4 :
//     Enter value for x and y
//8
//0
//Please enter y value again
//2
//4
//End code
