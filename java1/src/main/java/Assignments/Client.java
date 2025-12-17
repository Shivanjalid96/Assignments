package Assignments;

import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;

public class Client {
    public static void main(String[] args) {

       // Queue<Integer> que = new PriorityQueue<Integer>();

//        que.add(12);
//        que.add(124);
//
//        System.out.println(que.remove());

//        System.out.println(que.peek());
//        System.out.println(que.peek());

//        System.out.println(que.offer(12));
//        System.out.println(que.offer(124));
//
//        System.out.println(que);

        PriorityQueue<String> pri = new PriorityQueue<String>(10);

        pri.add("Java");
        pri.add("c/cpp");
        pri.add("Python");

        Object obj[] = pri.toArray();
        for (int i=0; i<obj.length;i++){
            System.out.println(obj[i]);

//        Iterator itr = pri.iterator();
//        while ((itr.hasNext())){

          //  System.out.println(pri.offer("Flutter"));

           // System.out.println(itr.next());
        }
       // pri.clear();

       // System.out.println(pri.contains("Java"));
    }
}
