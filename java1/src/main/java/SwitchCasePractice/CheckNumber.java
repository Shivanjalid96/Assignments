package SwitchCasePractice;

public class CheckNumber {
    public static void main(String[] args) {

        int num =9;

        switch (num){
            case 1 :
                System.out.println("One");
                break;
            case 2:
                System.out.println("Two");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("Four");
                break;
            case 5:
                System.out.println("Five");
                break;
            default:
                if (num>5){
                    System.out.println(num + "is greater than 5");
                }else {
                    System.out.println(num + " is less than 1");
                }
                break;
        }
    }
}
