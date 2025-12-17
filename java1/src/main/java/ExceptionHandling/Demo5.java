package ExceptionHandling;

public class Demo5 {

    static void fun(){
        System.out.println("10/0");
    }
    public static void main(String[] args) {

        System.out.println("Start fun");
        fun();

        //System.out.println(10/0);
        System.out.println("End fun");
    }

}
