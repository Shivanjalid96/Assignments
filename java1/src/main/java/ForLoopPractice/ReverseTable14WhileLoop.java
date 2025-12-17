package ForLoopPractice;

public class ReverseTable14WhileLoop {
    public static void main(String[] args) {

        int x = 14;
        int j = 10;

        while(j>=1){
            if (x==1){
                System.out.println(x*j);
            }else{
                System.out.println( x * j + " ");
                j--;
            }
            System.out.println();
        }
    }
}
