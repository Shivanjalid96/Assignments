package CoreJava1;

public class Outer11 {

    static int x = 10;
    int y = 20;


    static void run() {
        System.out.println("In static method");
    }

    static void fun() {
        System.out.println("In non-static method");
    }

    static class Inner {
        Inner() {
            System.out.println(x);
           // System.out.println(y);     // error - non static cant access

            run();
            fun();
        }

    }
}
class Client{
    public static void main(String[] args) {

       Outer11.Inner obj1 = new Outer11.Inner();  //

//        Outer11 obj = new Outer11();
//
//        System.out.println(obj.x);
//        System.out.println(obj.y);
//
//        run();
//        fun();
    }
}
