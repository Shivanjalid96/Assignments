package ForLoopPractice;
//using while loop  print 3 digits numbers after 100

public class C4W {
    public static void main(String[] args) {

        int i =100;

        while(i<=103){
            if(i<100){
                System.out.println(i + " ");
            }else{
                System.out.println(i++);
            }
        }
        System.out.println();
    }
}
