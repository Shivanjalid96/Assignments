package Assignments;
import java.util.*;

public class Client2 {
    public static void main(String[] args) {

       Deque<Character> dq = new ArrayDeque<Character>();

       dq.add('A');
       dq.addFirst('B');
       dq.addLast('C');
       dq.addFirst('D');

        System.out.println(dq.offer('E'));
        System.out.println(dq.offerFirst('F'));
        System.out.println(dq.offerLast('G'));
    }
}
