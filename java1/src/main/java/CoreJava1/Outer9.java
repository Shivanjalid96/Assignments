package CoreJava1;

public class Outer9 {
    static int x = 10;
    static void fun(){
        System.out.println("In fun");
    }

    public static void main(String[] args) {
        System.out.println(x);
        fun();
    }
}
class Cliente{
    public static void main(String[] args) {

        System.out.println(Outer9.x);     // call by class name
        Outer9.fun();
    }
}