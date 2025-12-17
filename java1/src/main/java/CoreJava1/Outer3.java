package CoreJava1;

public class Outer3 {

    int x =10;

    Outer3(){
        System.out.println(" Constructor - Outer");
    }

    void fun(){
        System.out.println("In fun -outer");
    }

    class Inner{

        Inner(){
            System.out.println("Constructor - Inner");
        }
    }

void run(){
    System.out.println("In run =outer");
}

    public static void main(String[] args) {

        Outer3 obj = new Outer3();           //
        Inner objInn = obj.new Inner();

        System.out.println(obj.x);

        obj.fun();
        obj.run();
    }
}
