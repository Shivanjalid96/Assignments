package WhileLoopPractice;

public class Program6 {
    public static void main(String[] args) {

        int num = 93079224;
        int count = 0;

        for (int i =num; i!=0; i/=10){
            count++;
        }
        System.out.println(count);
    }
}
