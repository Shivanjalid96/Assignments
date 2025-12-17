package SwitchCasePractice;

public class CheckEvenOdd {
    public static void main(String[] args) {

        int num = 25;
        switch (num% 2){
            case 0:
                System.out.println(num + ": is an even number");
            case 1 :
                System.out.println(num + " : is an odd number");
                break;
        }
    }
}
