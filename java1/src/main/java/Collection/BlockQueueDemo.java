package Collection;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.*;

public class BlockQueueDemo {
    public static void main(String[] args)throws InterruptedException {

        BlockingQueue bq = new PriorityBlockingQueue();

        bq.put(10);
        bq.put(20);
        bq.put(30);

        System.out.println(bq);
    }
}
