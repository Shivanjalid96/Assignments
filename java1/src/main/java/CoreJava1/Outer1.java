package CoreJava1;

public class Outer1 {

    class Inner{

        Inner(){
            System.out.println("In Inner Constructor");
        }
    }

    public static void main(String[] args) {
      //  Inner obj = new Inner();   // error : non static variable this can not be
//                                   referenced from static context ( this is sent to
//                                    constructor when object creation)
    }
}
