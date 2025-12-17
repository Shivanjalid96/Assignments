package BasicWhilePractice;

public class WeeklyDayWhile {
    public static void main(String[] args) {

        int day = 7;

        if (day<0){
            System.out.println("Invalid Date");
        }else{
            for (;day>=0; day-- ){

                if (day==0){
                    System.out.println(day+ "days Assignment is Overdue");
                }else if (day ==1){
                    System.out.println(day + "day remaining");
                }else{
                    System.out.println(day + " day remaining");
                }
            }
        }
    }
}
//7 day remaining
//6 day remaining
//5 day remaining
//4 day remaining
//3 day remaining
//2 day remaining
//1day remaining
//0days Assignment is Overdue