package IfElsePractice;

public class StudentsGrades {
    public static void main(String[] args) {

        float percent = 34.0f;
        if (percent<35){
            System.out.println("Failed");

        } else if (percent>=35 && percent <55) {
            System.out.println("Pass");

        } else if (percent>=55 && percent<65) {
            System.out.println("Passed : Second class");

        } else if (percent>=65 && percent <75){
            System.out.println("Passed : First class ");

        } else if (percent>=75 && percent <=100) {
            System.out.println("Passed : First class with distinction");

        }else {
            System.out.println("Invalid Input");
        }
    }
}
