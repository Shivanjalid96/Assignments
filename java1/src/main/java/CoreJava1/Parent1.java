package CoreJava1;

public class Parent1 {
//    int x = 10;
//
//    Parent1() {
//        System.out.println("Parent Constructor");
//    }
//
//    void fun() {
//
//        System.out.println("In fun");
//    }
//}
//    class Child1 extends Parent1 {
//
//        int y = 20;
//
//        Child1() {
//            System.out.println("Child Constructor");
//        }
//
//        void run() {
//            System.out.println("In run");
//        }
//
//        public static void main(String[] args) {
//
//            Child1 obj = new Child1();
//
//            System.out.println(obj.x);
//            System.out.println(obj.y);
//
//            obj.fun();
//            obj.run();
//        }


        int x = 10;

        Parent1() {
            System.out.println("Parent Constructor");
        }

        void fun() {

            System.out.println("In fun");
        }
    }
    class Child1 extends CoreJava1.Parent1 {

        int x = 20;

        Child1() {
            System.out.println("Child Constructor");
        }

        void run() {
            System.out.println("In run");
        }

        public static void main(String[] args) {

            Child1 obj = new Child1();

            System.out.println(obj.x);
            System.out.println(obj.x);

            obj.fun();
            obj.run();
        }
    }




