package ExceptionHandling;

import javax.imageio.IIOException;
import  java.io.*;
public class ExceptionDemo {

    public static void main(String[] args)throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("enter Your Age :");

        int age = 0;
        try{
            age = Integer.parseInt(br.readLine());
        }catch(IIOException ioe){

            System.out.println("Connection Break");
        }catch(NumberFormatException nfe) {

            System.out.println("Wrong Input");
        }
            System.out.println("End Main");
        }
}
