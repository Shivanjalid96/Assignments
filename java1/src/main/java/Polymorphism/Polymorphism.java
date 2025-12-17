package Polymorphism;

public class Polymorphism {
    void fun(int x){
        System.out.println("fun -int");
    }
    void dun(char x){
        System.out.println("fun -char");
    }
    void fun(float x){
        System.out.println("fun -float");
    }

    public static void main(String[] args) {

        Polymorphism obj = new Polymorphism();
       // obj.fun();          // Error : no suitable method found for fun(no arguments)

        obj.fun(25);
        obj.fun('A');
        obj.fun(25.8f);
//      obj.fun(25.8);       // no suitable method found
    }
}
