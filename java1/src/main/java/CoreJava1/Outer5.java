package CoreJava1;

public class Outer5 {
    Outer5(){
        System.out.println("Outer Constructor");
    }
    class Inner{
        Inner(){
            System.out.println("Inner Constructor");
        }
    }

    public static void main(String[] args) {

        Outer5 OutObj1 = new Outer5();
        Outer5 OutObj2 = new Outer5();

        Inner obj = OutObj1.new Inner();
    }
}
