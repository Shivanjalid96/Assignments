package Multithreading;

public class ThreadPriority extends Thread {
    public void run(){
        System.out.println(getPriority());
        System.out.println(Thread.currentThread().getPriority());
    }
}
class Client3{
    public static void main(String[] args) {
        System.out.println(Thread.currentThread);


    }
}