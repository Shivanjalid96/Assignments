package CoreJava1;

public class Demo13 {
    void fun(){
        System.out.println("In fun");
    }
}
class DemoChild extends Demo13{

    void fun(){
        System.out.println("In fun DemoChild");
    }
    void run(){
        System.out.println(" In run DemoChild");
    }
}
class Outer13{
    public static void main(String[] args) {

        Demo13 obj = new Demo13();
        obj.fun();
       // obj.run();     // Error

        DemoChild obj1 = new DemoChild();
        obj1.fun();
        obj1.run();    // No error

      //  DemoChild obj2 = new Demo13();   // Error -
        // obj2.fun();
       // obj2.run();

    }
}
