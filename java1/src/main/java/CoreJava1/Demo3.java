package CoreJava1;

public class Demo3 {

    public static Demo3 obj;
    int x = 10;
    int y = 20;

    Demo3(int x,int y) {
        System.out.println("In constructor");

        System.out.println(x);
        System.out.println(y);

         x = x;
        y = y;
    }

void printData(){
    System.out.println(x);
    System.out.println(y);
}
}

class ConstrDemo3 {

    public static void main(String[] args) {

        Demo3.obj = new Demo3(30, 40);
        Demo3.obj.printData();
    }
}