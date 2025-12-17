package ExceptionHandling;

public class Demo9 {
    public static void main(String[] args) {

        System.out.println("Start Code");
       // System.out.println("10/0");

        throw new ArithmeticException("/ by zero");  //  after throw not exist any line because throw  direct out of code
        //System.out.println("End Code");

    }
}
