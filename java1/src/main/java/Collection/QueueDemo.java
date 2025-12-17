package Collection;

import java.util.*;

public class QueueDemo {
    public static void main(String[] args) {

        Queue que = new LinkedList();

        que.offer(10);
        que.offer(30);
        que.offer(20);
        que.offer(50);
        que.offer(40);

        System.out.println(que);  //[10, 30, 20, 50, 40]

        System.out.println(que.peek());         // 10
        System.out.println(que.element());   // 10

        System.out.println(que);  //[10, 30, 20, 50, 40]
        System.out.println(que.poll());   // 10
        System.out.println(que.remove());  //30

        System.out.println(que);  // [20, 50, 40]
    }
}


//[10, 30, 20, 50, 40]
//10
//10
//[10, 30, 20, 50, 40]
//10
//30
//[20, 50, 40]