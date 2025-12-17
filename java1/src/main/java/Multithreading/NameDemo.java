package Multithreading;

public class NameDemo extends Thread {

    NameDemo(String str){

        super(str);
    }

    public void run(){

        System.out.println(getName());
        System.out.println(Thread.currentThread().getName());
    }

}
class Client2{

    public static void main(String[] args) {

        System.out.println(Thread.currentThread().getName());

        NameDemo t1 = new NameDemo("Shiv");  // create constructor and call String by super -New Thread name change Thread-0 to Shiv

        //t1.setName("Shivanjali");

        t1.start();
        t1.setName("Shivanjali");

        System.out.println(t1.getName());
    }
}
