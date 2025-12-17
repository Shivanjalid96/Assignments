package CoreJava1;

class Parent7{

}
class Child7 extends Parent7{

}

public class Parent8 {

    void fun(Parent obj){
        System.out.println("In fun -Parent");
    }

    void fun(Child obj){
        System.out.println("In fun-Child");
    }
}
class Outerg{
    public static void main(String[] args) {

        Parent8 obj = new Parent8();

        obj.fun(new Parent());
         obj.fun(new Child());
    }
}
