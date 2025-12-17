package CoreJava1;

public class Ambigious {

    void fun(int x,float y){
        System.out.println("int-float");
    }

    void fun(float x,int y){
        System.out.println("float-int");
    }

    public static void main(String[] args) {

        Ambigious obj = new Ambigious();

        // obj.fun(10,20);  // Error
    }
}
