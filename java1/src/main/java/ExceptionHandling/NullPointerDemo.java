package ExceptionHandling;

public class NullPointerDemo {

    void fun(){
        System.out.println("In fun");
    }
    void gun(){
        System.out.println("In gun");
    }
}
class Clientt{

    public static void main(String[] args) {

        NullPointerDemo obj = new NullPointerDemo();
        obj.fun();

        obj = null;

        obj.gun();
    }
}