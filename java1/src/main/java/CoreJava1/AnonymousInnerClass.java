package CoreJava1;

public class AnonymousInnerClass {


    void fun() {
        System.out.println("In fun");
    }
}
class Outerc{
    public static void main(String[] args) {

        AnonymousInnerClass obj =new AnonymousInnerClass(){

        };
        obj.fun();
    }
}