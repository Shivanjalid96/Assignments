package CoreJava1;

public class Ajava {
    static int x =10;
    int y= 20;

    Ajava(){
        //super()
        //y = 20
        System.out.println("In Constructor");
    }
    static{
        System.out.println("Static block");
    }
    {
        System.out.println("Instance block");
    }
    void fun(){
        System.out.println("Non-static method");
    }
    static void run(){
        System.out.println("Static method");
    }

    public static void main(String[] args) {

        Ajava obj = new Ajava();
        obj.fun();
    }
}

