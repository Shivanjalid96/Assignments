package Polymorphism;

public class Demo1 {
    static int x = 10;
    int y = 20;

    static  {
        //x=10
        System.out.println("Static block 1");
        //System.out.println(x);
    }
    static{
        System.out.println("Static block 2");
    }
    static{
        System.out.println("Static block 3");
    }

    static void run(){
        System.out.println("Static method");
    }

    public static void main(String[] args) {

        System.out.println("In main");
        run();
    }
}
