package CoreJava1;

public class Demo15 {

    void fun(char s){
        System.out.println(" In fun -char");
    }

//    void fun(short){
//        System.out.println(" In fun short");     // short& byte not run,not support
//    }

    void fun(){                    // fun(void)
        System.out.println("In fun -no para");
    }

    void fun(int x){                   // fun(int)
        System.out.println("In fun -int");
    }

    void fun(float x){               // fun(float)
        System.out.println("In fun -float");
    }
//    void fun(int z){
//        System.out.println(" In fun -int");   // method signature same of int /already defined
//    }
    void fun(int z,int x){          //fun(int,int)
        System.out.println("In fun int");
    }
    void fun(long d){
        System.out.println("In fun long");
    }
}
class Outeraa{
    public static void main(String[] args) {

        Demo15 obj = new Demo15();
        obj.fun();
        obj.fun(10);
        obj.fun('A');
        obj.fun(1,2);
        obj.fun(10L);
        obj.fun(1001001000);
        obj.fun(1.2f);

    }

}
