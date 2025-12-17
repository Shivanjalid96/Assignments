package ExceptionHandling;

import java.io.*;

public class Demo2 {



        void fun () throws IOException {

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("Enter integer values : x");
            int x = Integer.parseInt(br.readLine());

            System.out.println("Enter integer value : y");
            int y = Integer.parseInt(br.readLine());

            System.out.println(x / y);
            System.out.println("End code");
        }

    public static void main(String[] args)throws IOException {

            Demo2 obj = new Demo2();
            obj.fun();
    }
    }


