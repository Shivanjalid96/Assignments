package SwitchCasePractice;

public class Remarks {
    public static void main(String[] args) {

        char  remark = 'A';

        switch (remark){
            case 'O':
                System.out.println("Outstanding");
                break;
            case 'A':
                System.out.println("Excellent");
                break;
            case 'B':
                System.out.println("Very Good");
                break;
            case 'C':
                System.out.println("Good");
                break;
            case 'D':
                System.out.println("Fair");
                break;
            default:
                System.out.println("Invalid Ramark");
        }

    }
}
