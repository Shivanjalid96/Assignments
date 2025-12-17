package JavaPractice;

public class DivisibleOrNotCheck {
    public static void main(String[] args) {

        int r= 25;

        if (r %2==0 && r % 5==0 && r % 10==0){

            System.out.println(r + " is number divisible by 2,5 & 10");
        } else if (r%2==0) {
            System.out.println(r+ " is number divisible by 2");

        } else if (r %5==0) {
            System.out.println(r + " is number divisible by 5");

        } else if (r % 10==0) {
            System.out.println(r + " is number divisible by 10");

        }else {
            System.out.println(r + " Is not divisible by 2,5&10");
        }
    }
}
