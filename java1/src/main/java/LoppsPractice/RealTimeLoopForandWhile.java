package LoppsPractice;

public class RealTimeLoopForandWhile {
    public static void main(String[] args) {

        int totalStud = 25;
        int StudPresent = 10;

        for (int roll=1; roll<=totalStud; roll++){
            boolean present = roll<= StudPresent;

            while(present){
                System.out.println("Roll:" + roll + "Present");
                break;
            }
            if (!present){
                System.out.println("Roll:" + roll + "Absent");
            }
        }
    }
}
