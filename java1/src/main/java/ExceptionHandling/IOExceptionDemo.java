package ExceptionHandling;

//import java.io.BufferedReader;
import java.io.*;
//import java.io.InputStreamReader;

public class IOExceptionDemo extends Throwable {
    public static void main(String[] args)throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Enter first String");
        String str1 = br.readLine();
        System.out.println(str1);

        br.close();

        System.out.println("Enter second Line");
        String str2 = br.readLine();
        System.out.println(str2);
    }
}
