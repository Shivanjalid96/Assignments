package CoreJava1;

public class Outer2 {

    Outer2(){
        System.out.println("In Outer Constructor");
    }
    class Inner {
        Inner(){
            System.out.println("In Inner Constructor");
        }
    }

    public static void main(String[] args) {

       // Outer2 outObj = new Outer2();
        Inner obj = new Outer2().new Inner();
    }
}
