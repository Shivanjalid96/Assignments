package CoreJava1;

public class Outer6 {

    int x = 10;
    static int y = 20;

    Outer6(){
        System.out.println("Outer Constructor");
    }

//    void fun(){
//     static int r = 10;
//
//        System.out.println("");
//    }

    class Inner {

        static int z = 30;

        Inner(){                  //Inner class is non-static so static cant access in tInner class

            System.out.println("Inner Constructor");
            System.out.println(x);
            System.out.println(y);
            System.out.println(z);
        }
    }

    public static void main(String[] args) {

        //System.out.println(y);

        Outer6 outObj1 = new Outer6();
        Inner outObj = outObj1.new Inner();  //Inner class access all things of outer class

    }
}
