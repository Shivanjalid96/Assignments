package Polymorphism;

public class Demo7 {
    void fun(){
        System.out.println("In fun -Demo7");
    }
}
class Outer{
    public static void main(String[] args) {

        Demo7 obj = new Demo7(){
          void fun(){
              System.out.println("In fun -Outer");
          }
        };
        obj.fun();
    }
}
