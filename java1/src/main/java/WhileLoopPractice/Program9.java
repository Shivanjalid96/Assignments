package WhileLoopPractice;

public class Program9 {
    public static void main(String[] args) {

        int num =121;
        int reverseNum = 0;
        int temp = num;

        for (int i=temp; i !=0; i/=10){
            reverseNum = reverseNum* 10+(i% 10);
        }
        if (num==reverseNum){
            System.out.println("Equal");
        }else {
            System.out.println("not equal");
        }
    }
}
