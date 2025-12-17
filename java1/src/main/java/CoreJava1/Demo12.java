package CoreJava1;

public class Demo12 {
    void fun(){
        System.out.println("In fun");
    }
}
class Xyz{
    public static void main(String[] args) {

        Demo12 obj = new Demo12(){        // anonymous inner class - because this class has no name

        };

        obj.fun();
    }
}
