package CoreJava1;

public class Outer4 {
    class Inner {
        Inner() {
            System.out.println("Inner Constructor");
        }
    }
}
class Clientd {
    public static void main(String[] args) {

        // Inner obj = new Outer4().new Inner();  //  error : can not find symbol

        Outer4.Inner obj = new Outer4().new Inner();
    }
}
