package CoreJava1;

public class Parent {
//    Parent() {
//        System.out.println("Parent1");
//    }
//}
//class Parent2 {
//    Parent2() {
//        System.out.println("Parent1");
//    }
//}
//        class Child extends Parent,Parent2 {                 // multiple classes not extends class
//            Child() {
//                System.out.println("Child");
//            }

    int s = 10;
   static  int d = 20;
   Parent(){
       System.out.println("Parent Constructor");
   }
    void fun(){
        System.out.println("In fun");
    }
    static void run() {
        System.out.println("In run");
    }
       }
class Child extends Parent{
    Child(){
        System.out.println("Child Constructor");
            }

    public static void main(String[] args) {
        Child obj = new Child();
        System.out.println(obj.s);
        System.out.println(obj.d);
        obj.fun();
        obj.run();
    }
}
