package BasicWhilePractice;

public class DivisibleByFourAndFiveWhile {
    public static void main(String[] args) {

        int i = 100;

        while (i>=24){
            if (i%4==0 && i %5==0){
                System.out.println(i + " ");
            }
            i--;
        }
        System.out.println();
    }
}
//100
//80
//60
//40

