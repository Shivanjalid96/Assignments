package CoreJava1;

public class Demo4 {
    public static Demo4 obj;
    int x = 10;
    int y = 20;

    Demo4(int x,int y) {

        System.out.println("In constructor");
        System.out.println(x);
        System.out.println(y);
        this.x = x;
        this.y = y;

    }
    void printData() {

        System.out.println(x);
        System.out.println(y);
    }
}
class constrDemo {

    public static void main(String[] args) {

        Demo4.obj = new Demo4(30,40);
        Demo4.obj.printData();
    }
}
