package Collection;


import java.util.concurrent.*;

public class BlockingQueueDemo {
    public static void main(String[] args)throws InterruptedException {

        BlockingQueue bq = new ArrayBlockingQueue(3);


        bq.put(10);
        bq.put(20);
        bq.put(30);
     //   bq.put(40);

        System.out.println(bq);

        bq.put(40);
        System.out.println(bq);

    }
}
