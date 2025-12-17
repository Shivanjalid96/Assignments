package CoreJava1;

public class Outer7 {
    void fun() {

        System.out.println("In fun");

        class Inner {

            Inner() {
                System.out.println("Constructor - Inner");
            }

            void run() {
                class Inner2 {

                }
                class Inner3 {
                }
                Inner2 obj = new Inner2();
            }
        }
        class Inner5 {

        }
        Inner obj = new Inner();
        obj.run();
    }
        public static void main (String[] args){

            Outer7 obj = new Outer7();
            obj.fun();
        }
    }

