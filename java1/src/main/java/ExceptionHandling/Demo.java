package ExceptionHandling;

//interface Demo {
//    void m1();
//}
//class Outer{
//    public static void main(String[] args) {
//
//      //  Demo obj = m1()-> {        // Error
//            System.out.println(" In m1-Outer$1");
//       // };
//       // obj.m1();
//    }
//}

interface Demo {

    void m1(int x,int y);
    //default void m2(){     // in static get error

    }

//}
class Outer{
    public static void main(String[] args) {

        Demo obj = (int x,int y)-> {
            System.out.println("Anonymous method");
            System.out.println(x+y);
        };
        obj.m1(10,20);
    }
}