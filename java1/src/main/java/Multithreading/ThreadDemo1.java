package Multithreading;

public class ThreadDemo1 extends Thread {

    public void run(){
        for (int  i=0; i<=10; i++){
            System.out.println("In run-ThreadDemo1");
        }
    }
}
class MyThread extends Thread{

    public  void run(){
        for (int  i=0; i<=10; i++){
            System.out.println("In run-MyThread");
        }
    }
}
class Clientt {
    public static void main(String[] args) {

        MyThread mt1 = new MyThread();  //New/born - Thread-0
        mt1.start();

        MyThread mt2 = new MyThread();        //New/born - Thread-1
        mt2.start();

        MyThread mt3 = new MyThread();        //New/born - Thread-2
        mt3.start();
    }

}