package CoreJava1;

public class Outerr {
    Outerr(){
        System.out.println("Constructor -Outer" );
    }

    class Inner1{

        Inner1(){
            System.out.println("Constructor Inner1");

        }
        class Inner2{

            Inner2(){
                System.out.println("Constructor Inner2");
            }
        }
    }

    public static void main(String[] args) {

             Outerr outObj = new Outerr();
             Inner1 innerObj = outObj.new Inner1();
             Inner1.Inner2 innerObj2 = innerObj.new Inner2();

             Inner1.Inner2 obj = new Outerr().new Inner1().new Inner2();

    }
}
