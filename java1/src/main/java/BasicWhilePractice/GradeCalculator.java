package BasicWhilePractice;

public class GradeCalculator {
    public static void main(String[] args) {

        int subject1 =67;
        int subject2 =87;
        int subject3 =45;
        int subject4 =90;
        int subject5 =50;

        int totalMarks = subject1 + subject2 + subject3 + subject4 + subject5;

        if (subject1>=40 && subject2>=40 && subject3>=40 && subject4 >=40 && subject5>=40){

            switch(totalMarks/5/10){
                case 9:
                    System.out.println("Grade:First class with distinction");
                    break;
                case 8:
                    System.out.println("Grade: First class");
                case 7:
                    System.out.println("Grade: Second class");
                default:
                    System.out.println("Grade:Pass");
                    break;
            }
        }else{
            System.out.println("You failed th exam");
        }
    }
}
