package JavaPractice;

public class BitwiseOperatorDemo {
    public static void main(String[] args) {

        int num1 = 4;
        int num2 = 32;

        System.out.println(num1&num2);

        int tempNum = num2&num1;
        System.out.println(tempNum);

        System.out.println(num1/num2);
        System.out.println(num2/num1);

        int num =num1^num2;
        System.out.println(num);

        System.out.println(num1<<2);
        System.out.println(num2>>2);

    }
}
//0
//0
//0
//8
//36
//16
//8
