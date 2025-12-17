package Polymorphism;

interface Demo6 {

     public void m1();
    public void m2();
}
abstract class DemoChildd implements Demo6{

   public void m1(){

    }
     public void m2(){

    }
}
class Client5{
    public static void main(String[] args) {

      //  Demo6 obj = new Demo6();      // can not be instantiated
       // Demo6 obj1 = new DemoChildd() ;
    }
}
