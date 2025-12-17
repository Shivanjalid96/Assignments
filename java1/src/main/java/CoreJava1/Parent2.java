package CoreJava1;

public class Parent2 {
//    void fun(){
//        System.out.println("In fun- Child");
//    }
//    void run() {
//        System.out.println("In run - Child");
//    }
//
//    public static void main(String[] args) {
//        Parent2 obj = new Child();
//
//    }

    void fun(){
        System.out.println("In fun- Parent");
    }
    void run(){

        System.out.println("In run - Parent");
    }
    void gun(){
        System.out.println("In gun - Parent");
    }
}
class Childd extends Parent2{

   void fun(){
       System.out.println("In fun - Child");
   }
   void gun(){
       System.out.println("In run - Child");
   }
//   void mun(){
//       System.out.println("In mun - Parent");
//   }
}
class Clients {
    public static void main(String[] args) {


        Childd c = new Childd();
        c.fun();
        c.run();
        c.gun();

        Parent2 f = new Childd();
          f.fun();
        f.run();
        f.gun();
    }
}