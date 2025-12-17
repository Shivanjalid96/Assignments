package JavaPractice;

public class Calculator {
    public static void main(String[] args) {

        int a = 7;
        int b = 12;

        int add = a + b;
        int sub = a - b;
        long mul = a * b;
        double div = a / b;

        b += 13;

        System.out.println(("Addition :"+ add));       //19
        System.out.println(("Subtraction : "+ sub));    //-5
        System.out.println("Multiplication :" + mul);   // 84
        System.out.println("Division :" + div);         //0.0
        System.out.println("Shorthand(+=) :" + b);      //25

        int c =0;

        System.out.println(++c + ++c + ++c);     // 6
        System.out.println(c++ + c++ + c++);    //12
    }
}

//Addition :19
//Subtraction : -5
//Multiplication :84
//Division :0.0
//Shorthand(+=) :25
//6
//12
