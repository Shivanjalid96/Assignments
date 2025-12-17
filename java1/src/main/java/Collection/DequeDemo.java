package Collection;

import java.util.Deque;
import java.util.LinkedList;

public class DequeDemo {
    public static void main(String[] args) {

        Deque que = new LinkedList();

        que.offer(10);
        que.offer(20);
        que.offer(30);
        que.offer(40);

        System.out.println(que);  // [10, 20, 30, 40]

        que.offerFirst(5);
        que.offerLast(50);

        que.pollFirst();  // delete 5
        que.pollLast();  //delete 50

        que.peekFirst();  //only peek not print
        que.peekLast();

        System.out.println(que);    // [10, 20, 30, 40]
    }
}
