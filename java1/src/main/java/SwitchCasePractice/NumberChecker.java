package SwitchCasePractice;

public class NumberChecker {
    public static void main(String[] args) {

       int num1 = 10;
       int num2 = 10;

       if (num1>0 && num2 >0){

           int result =num1*num2;
           System.out.println("The result of Multiplication :"+result);

           switch (result%2){
               case 0:
                   System.out.println("The result is even");
                   break;
               case 1:
                   System.out.println("The result is odd");
                   break;
           }
       }else {
           System.out.println("Sorry,negative numbers are not allowed");
       }
    }
}
