package ExceptionHandling;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.*;

public class Demo8 {

    void fun() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        br.close();

        try {
            String str = br.readLine();
        }catch(IOException e){
            System.out.println("Connection close");
        }
       // System.out.println(str);
    }

    public static void main(String[] args)throws IOException {

        Demo8 obj =new Demo8();
        obj.fun();
    }
}
