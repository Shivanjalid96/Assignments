package Assignments;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class Demo8 {
    public static void main(String[] args) {
//
//        ArrayList<Integer> arr = new ArrayList<Integer>(5);
//
//        arr.add(10);
//        arr.add(11);
//        arr.add(12);
//        arr.add(15);
//        arr.add(18);
//
//        System.out.println(arr.subList(0,3));

//        ListIterator<Integer> itr = arr.listIterator(3);
//
//        while (itr.hasNext()){
//
//            System.out.println("\t"+itr.next());
//            System.out.println();
//        }

//        Iterator<Integer> itr =arr.iterator();
//        while(itr.hasNext());
//        {
//
//            System.out.println("]t" + itr.next());
//        }
//        System.out.println();

//        ArrayList<Short>shlist =new ArrayList<>(10);
//
//        System.out.println(shlist.size());


        LinkedList<Demo8>LL =new LinkedList<>();

        for(int i=0; i<5; i++);
        {

            Demo8 obj = new Demo8();

            LL.add(obj);
        }
        for (Demo8 ob:LL)
            System.out.println(ob);
    }
}
