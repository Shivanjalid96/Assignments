package Polymorphism;

abstract class Parent1 {

    void career(){
        System.out.println("Software Engg");
    }

   abstract  void marry() ;

}
class Child1 extends Parent1{                     //Error  : when it has not body
    void marry(){
        System.out.println("Kriti");
    }


}
class Client{
    public static void main(String[] args) {

       Parent1 obj = new Child1() ;           // Error : can not create Object of abstract class
      // Child1 obj1 = new Child1() ;            // Error : cant create obj when abstract class
        obj.marry();
        obj.career();

    }
}