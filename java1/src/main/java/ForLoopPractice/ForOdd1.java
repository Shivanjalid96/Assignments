package ForLoopPractice;

public class ForOdd1 {
    public static void main(String[] args) {

        int i= 1;
        int j = 70;

        while(i<=j){
            if (i % 2 !=0){
                System.out.println(i + " ");
            }
            i++;
        }
        System.out.println();
    }
}
