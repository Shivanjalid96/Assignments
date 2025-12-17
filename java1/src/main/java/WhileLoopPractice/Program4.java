package WhileLoopPractice;

public class Program4 {
    public static void main(String[] args) {

        int start = 0;
        int end = 5;

        for (int i = start; i<= end; i++){

            if (i%2==0){
                System.out.println((char)(65 + i) + " ");
            }else{
                System.out.println(i+ " ");
            }
        }
    }
}
//A
//1
//C
//3
//E
//5
