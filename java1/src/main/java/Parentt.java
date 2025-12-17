public class Parentt {
    void fun(){

        System.out.println("In fun - Parentt");
    }
    void run(){
        System.out.println("In run- Parent");
    }
}
class Child extends Parentt{         // extend keyword used for inherit class
    void fun(){
        System.out.println("In fun -Child");
    }
    void gun(){
        System.out.println("In run - Child");
    }
    public static void main(String[] args) {
        Parentt c = new Child();

        c.fun();
        c.run();

        System.out.println("In Child Class will Print :");

        Child d = new Child();

        d.gun();
        d.fun();
        d.run();
    }
}
