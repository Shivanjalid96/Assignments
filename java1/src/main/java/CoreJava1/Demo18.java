package CoreJava1;

public class Demo18 {
    void fun(Object x){

        System.out.println("In fun");
    }
}
class Outern{
    public static void main(String[] args) {

        Demo18 obj = new Demo18();
        obj.fun(10);
       // obj.fun(new Integer(10));  error
    }
}
