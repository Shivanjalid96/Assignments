package ExceptionHandling;
//
//public class Parent {
//
//    private void fun(){
//        System.out.println("In fun - Parent");
//    }
//}
//class Child extends Parent{
//
//   private void fun(){
//        System.out.println("In fun - Child");
//    }
//
//}
//class Client {
//    public static void main(String[] args) {
//
//        Parent obj = new Child();
//       // obj.fun();
//    }
//}



// Note : static method can not override but inherit
//        Static method called as class method and bind strictly with class



// Method Hiding :-

// public class Parent{
//
//     static void fun(){
//         System.out.println("In fun -Parent");
//     }
//}
//class Child extends Parent{
//
//    static void fun(){
//         System.out.println("In fun Child");
//     }
//}
//class Client{
//    public static void main(String[] args) {
//
//        Child obj =new Child();
//        obj.fun();
//
//        Parent obj1 = new Parent();
//        obj1.fun();
//
//        Parent obj3 = new Child();    //Static method so not override
//        obj3.fun();
//
//       // Parent.fun();   // static method call by class name
//    }
//}


public class Parent{

    static int x = 10;
    static void fun(){
        System.out.println("In fun -Parent");
    }
}
class Child extends Parent{

     int x =20;      // variable depend on reference
    static void fun(){
        System.out.println("In fun- Child");
    }
}
class Client{

    public static void main(String[] args) {

        Parent obj1= new Parent();
        obj1.fun();
        System.out.println(obj1.x);   //10

        Child obj2 = new Child();
        obj2.fun();
        System.out.println(obj2.x);   // 20

        Parent obj3 = new Child();
        obj3.fun();
        System.out.println(obj3.x);   //10
    }
}















