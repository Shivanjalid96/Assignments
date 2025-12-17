package ExceptionHandling;

public class Demo11  extends RuntimeException{

    Demo11(String str){
        super(str);
    }
}
class Client1{

    static void fun(){
        throw new Demo11("Hello");
    }

    public static void main(String[] args) {

        fun();
       // throw new Demo11();
    }
}