package ExceptionHandling;

public class InterruptedExceptionDemo {
    InterruptedExceptionDemo()throws InterruptedException{

        System.out.println("In constructor");
        Thread.sleep(3000);
        System.out.println("End Constructor");
    }

    public static void main(String[] args)throws InterruptedException {

        System.out.println("Start Main");
        InterruptedExceptionDemo obj = new InterruptedExceptionDemo();
        Thread.sleep(5000);
        System.out.println("End main");
    }
}

//  Start Main
//  In constructor
//  End Constructor e
//  End main
