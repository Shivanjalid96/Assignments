public class StaticDemo {


    int x =10;   // non static
    static int y = 20;

    void fun(){
        System.out.println(" In fun");
    }

    static void run(){
        System.out.println("In run ");
    }

    public static void main(String[] args) {

        StaticDemo obj = new StaticDemo();

        System.out.println(obj.x);
        System.out.println(obj.y);   // in heap object present in object the pointer special
        // structure present that call address from method area in that present
        // it call static variable so static call by object name
        obj.fun();
        obj.run();

    }
}
