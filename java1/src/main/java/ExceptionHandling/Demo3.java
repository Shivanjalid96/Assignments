package ExceptionHandling;

//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;

 // without this 3 lines import packages use this import package

import java.io.*;

public class Demo3 {

    void fun()throws IOException{

        System.out.println("In fun");
    }

    public static void main(String[] args)throws IOException {

        Demo3 obj = new Demo3();
        obj.fun();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    }
}
