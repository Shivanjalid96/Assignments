package IfElsePractice;

public class NumberRange {

    public static void main(String[] args) {

        int num = 10000;

        if (num <= 10000 && num >= 1) {
            System.out.println(num + "is in the range of 1 to 10000");
        } else {
            System.out.println(num + "is not in the range of 1 to 10000");
        }
    }
}
//10000is in the range of 1 to 10000