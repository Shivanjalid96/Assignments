package ExceptionHandling;

// when exception is not handled by coder, that time jvm by default
//   provides Exception Handling

public class DefaultHandling {
    static void fun(int x, int y){

        System.out.println("Start fun");
        System.out.println(x/y);
        System.out.println("End main");
    }
    public static void main(String[] args) {

        int x = 10;
        int y = 0;  // Arithmetic Exception

        System.out.println("Start code");
        fun(x,y);
       // System.out.println(x/y);
        System.out.println("End code");
    }
}
