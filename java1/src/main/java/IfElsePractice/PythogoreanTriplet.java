package IfElsePractice;

public class PythogoreanTriplet {

    public static void main(String[] args) {

        int a = 15;
        int b = 20;
        int c = 25;

        if ( (a*a + b*b  ==c*c) || (a*a + c*c == b*b) || (b*b + c*c == a*a)){
            System.out.println("it is a Pythagorean Triplet");

        }else{
            System.out.println((" it is not a Pythagorean Triplet"));
        }

    }
}
