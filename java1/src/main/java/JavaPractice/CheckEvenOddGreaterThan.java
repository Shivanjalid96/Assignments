package JavaPractice;

public class CheckEvenOddGreaterThan {
    public static void main(String[] args) {

        int num =13;

        if (num==10){
            System.out.println(num +" : is an even number and equal to 10");

        }else if (num % 2 ==0 && num >10){
            System.out.println(num + " : is even number and greater than 10");

        }else if (num %2 ==00 && num <10){
            System.out.println(num+ " : is an even number and not greater than 10");

        } else if (num>10) {
            System.out.println(num + " : is an odd number and greater than 10");

        } else {
            System.out.println(num + " : is odd number and not greater than 10");
        }
    }
}
//13is an odd number and greater than 10