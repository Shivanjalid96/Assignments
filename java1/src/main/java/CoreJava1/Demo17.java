package CoreJava1;

public class Demo17 {
    void fun(String x){

        System.out.println("In fun");
    }
}
class Outers{

    public static void main(String[] args) {

        Demo17 obj = new Demo17();
        obj.fun("Shiv");
        obj.fun(new String ("Shivanjali"));
       // obj.fun(new StringBuffer("Deshmukh"));
    }
}
