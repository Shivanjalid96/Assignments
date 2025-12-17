package WhileLoopPractice;

public class Program7 {
    public static void main(String[] args) {

        int num = 214367689;
        int countTotal = 0;
        int count = 0;

        for (int i=num; i!=0; i/=10){
            countTotal++;
            if (i%2==1){
                count++;
            }
        }
        System.out.println("Odd count :"+ count);
        System.out.println("Even count:" +(countTotal -count));
    }
}
