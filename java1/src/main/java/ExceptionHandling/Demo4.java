package ExceptionHandling;

import java.io.IOException;

public class Demo4 {

    // exception not but I am throws exception

    void fun()throws InterruptedException,IOException,ArithmeticException{
        System.out.println("In fun");
    }

    public static void main(String[] args)throws  InterruptedException, IOException {

        Demo4 obj = new Demo4();
        obj.fun();
    }
}
