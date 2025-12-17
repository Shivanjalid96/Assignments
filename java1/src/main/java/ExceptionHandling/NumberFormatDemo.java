package ExceptionHandling;

import java.io.*;

public class NumberFormatDemo {
    public static void main(String[] args)throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter first data");
        int x = Integer.parseInt(br.readLine());
      //  System.out.println(str1);

        br.close();

        System.out.println("Enter second String");
    }
}
