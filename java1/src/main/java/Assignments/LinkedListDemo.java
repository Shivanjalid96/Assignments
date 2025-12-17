package Assignments;

import java.util.*;

public class LinkedListDemo {
    public static void main(String[] args) {

       // LinkedList<String> list = new LinkedList<>();

//        list.add("One");
//        list.add("Two");
//        list.add("Three");
//        list.add("Four");
//        list.add("Five");
//
//        String str  =list.pop();
//        System.out.println(list);
//        list.push(str);
//        System.out.println(list);

       // System.out.println(list.pop());
       // list.add("Six");

//        String str = list.pollLast();
//        System.out.println(str.concat(list.poll()));

//        System.out.println(list.pollFirst());
//        list.addFirst(list.pollLast());
//        System.out.println(list);

        //System.out.println(list.add(list.pollLast()));

        //System.out.println("The first:"+list.peekFirst());
//        list.poll();
//        System.out.println(list.pollLast());
//
//        System.out.println(list);

        //System.out.println(list.pollFirst());

       // System.out.println("The first:"+list.peekFirst());




//        LinkedList list = new LinkedList<>();
//
//        list.add("One");
//        list.add("Two");
//        list.add("Three");
//        list.add(9);
//        list.add("Two");
//        list.add(8);
//        list.add(20.5f);


//        System.out.println(list.removeFirstOccurrence("Two"));
//        System.out.println(list.removeLastOccurrence("Two"));
//        System.out.println(list.size());


//        System.out.println(list.removeFirstOccurrence("Two"));
//        System.out.println(list);

//        list.remove(4);
//        System.out.println(list);

      //  System.out.println(list.remove());




        LinkedList<Character>list = new LinkedList<>();

        String str = "C2W";

        list.add(str.charAt(0));
        list.add(str.charAt(1));
        list.add(str.charAt(2));

        Object[] arr = list.toArray();

        for (Object obj:arr)
            System.out.println(obj);
    }
}
