package Assignments;

import java.util.*;

public class Client1 {
    public static void main(String[] args) {

        Deque<Integer> dq = new ArrayDeque<Integer>();

        dq.add(1);
        dq.addFirst(2);
        dq.addLast(3);
        dq.addFirst(4);
        dq.addLast(5);
        dq.addFirst(6);
        dq.addLast(7);

        System.out.println(dq.element());
        System.out.println(dq.getFirst());
        System.out.println(dq.getLast());

    }
}
