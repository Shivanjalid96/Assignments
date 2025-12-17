package BasicWhilePractice;

public class WeeklyDay {
    public static void main(String[] args) {

        int day = 7;

            if (day>7 ||day<0){
                System.out.println("Invalid Date");
            }else {
                while (day>=0){
                    if(day==0){
                        System.out.println(day+ "day Assignment is overdue");
                    }else if (day==1){
                        System.out.println(day + " day remaining");
                    }else{
                        System.out.println(day + " day remaining");
                    }
                    day--;
                }
            }
        System.out.println();
        }
    }

