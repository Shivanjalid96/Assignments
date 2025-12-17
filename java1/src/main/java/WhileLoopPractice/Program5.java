package WhileLoopPractice;

public class Program5 {
    public static void main(String[] args) {

        int start = 0;
        int end = 10;

        char ch = 'Z';

        for(int i =start; i<=end; i++){
            if (i%2==1) {
                System.out.println((char) (ch - i) + " ");
            }else{
                System.out.println(i + " ");
            }
        }
        System.out.println();
    }
}
