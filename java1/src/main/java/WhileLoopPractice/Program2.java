package WhileLoopPractice;

public class Program2 {
    public static void main(String[] args) {

       int start = 150;
       int end = 198;

       for (int i =start; i<=end; i++){
           if (i*i% 2!=0){
               System.out.println(i + "");
           }
       }
        System.out.println();
    }
}
