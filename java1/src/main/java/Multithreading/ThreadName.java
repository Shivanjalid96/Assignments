package Multithreading;

public class ThreadName extends Thread {
    public void run(){

        System.out.println(Thread.currentThread());
        System.out.println(Thread.currentThread().getName());
        System.out.println(getName());       // because Thread has getName method so directly call getName
    }
}
class Client1  {
    public static void main(String[] args) {

        ThreadName t1 = new ThreadName();
        t1.start();

        System.out.println(Thread.currentThread());
        System.out.println(Thread.currentThread().getName());
      //  System.out.println(getName());   //Error:  not have getName method
    }
}


//Thread[main,5,main]
//main
//Thread[Thread-0,5,main]
//Thread-0
//Thread-0