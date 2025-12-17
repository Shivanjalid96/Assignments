package BasicWhilePractice;

public class DivisibleByFiveForLoop {
    public static void main(String[] args) {

        for (int i =50; i>=10; i--){
            if (i % 5==0){
                System.out.println(i + " ");
            }
        }
        System.out.println();
    }
}
//50
//45
//40
//35
//30
//25
//20
//15
//10