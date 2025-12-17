package JavaPractice;

public class CaseCheck {
    public static void main(String[] args) {

        char ch = 'S';
       // char cv = 'r';

        if (ch >='a' && ch<='z') {
            System.out.println((ch + " : is a lowercase character"));

        } else if (ch>='A' && ch<='Z') {
            System.out.println(ch + " : is UPPERCASE character");

        }else {
            System.out.println(ch + "Invalid Input");
        }
    }
}
//S : is UPPERCASE character

