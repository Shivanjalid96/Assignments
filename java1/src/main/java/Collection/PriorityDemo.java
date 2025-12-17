package Collection;

import java.util.PriorityQueue;

public class PriorityDemo {
    public static void main(String[] args) {

        PriorityQueue pq = new PriorityQueue();

        pq.offer(10);
        pq.offer(30);
        pq.offer(50);
        pq.offer(40);
        pq.offer(20);

        System.out.println(pq);  //[10, 20, 50, 40, 30]

        System.out.println(pq.peek());  // 10
        System.out.println(pq.peek());  //10

        System.out.println(pq.poll());  //10
        System.out.println(pq.poll());  //20
    }
}

//[10, 20, 50, 40, 30]