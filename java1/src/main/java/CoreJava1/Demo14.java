package CoreJava1;

public class Demo14 {

    void fun(){
        System.out.println("In fun Demo");
    }
}
class Outerz{
    public static void main(String[] args) {

        Demo14 obj3 = new Demo14();{


//       // void run() {
//                System.out.println("In run -Outer$1");
           }
//        }
//        obj3.fun();
//        obj3.run();
    }
}
