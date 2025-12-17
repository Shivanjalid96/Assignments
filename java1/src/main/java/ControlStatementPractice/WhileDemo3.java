package ControlStatementPractice;

public class WhileDemo3 {
    public static void main(String[] args) {

        int num = 10;
        int num1 = 1;

        while (--num>num1++){

            System.out.println(num + num1);
        }
        System.out.println("Value of num: "+num);
        System.out.println("Value of num1 :" + num1);
    }
}
// 11
//11
//11
//11
//Value of num: 5
//Value of num1 :6