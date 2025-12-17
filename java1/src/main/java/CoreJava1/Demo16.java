package CoreJava1;

public class Demo16 {
    void fun(int x){
        System.out.println("In fun -int");
    }
}
class Outerf{
    public static void main(String[] args) {

        Demo16 obj = new Demo16();

        obj.fun(10);
//        obj.fun(10L);      //Error - not transform
//        obj.fun(1.2f);
        obj.fun('A');
        obj.fun(1000000000);
    }
}
