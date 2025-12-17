package CoreJava1;

public class Ddemo {

    int x = 10;

    Ddemo(int x){

        System.out.println(x);
//        System.out.println(Inner.this.x);
//        System.out.println(Outer.this.x);
//        System.out.println(Ddemo.this);   //this is a place-holder at that time
//        System.out.println(this);
    }
    class Inner {

        int x = 50;

        Inner(int x){
            System.out.println(x);
            System.out.println(Inner.this.x);
            System.out.println(Ddemo.this.x);
        }
    }

    public static void main(String[] args) {

        Ddemo obj = new Ddemo(20);
        Inner obj1 = obj.new Inner(70);

    }
}
