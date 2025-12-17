package Multithreading;

public class Demo {
    Demo(){
        System.out.println("Demo Constructor");
    }

    public static void main(String[] args)throws Throwable {

       // super.finalize();
        System.out.println("Object gheun jatoy");
    }

}
class Client{
    static void fun(){

        Demo obj1 = new Demo();
        Demo obj2 = new Demo();
    }
}