package Assignments;

import java.util.ArrayList;
import java.util.ListIterator;

public class Demod2 {
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<Integer>(5);

        arr.add(10);
        arr.add(11);
        arr.add(12);
        arr.add(15);
        arr.add(18);

        ListIterator<Integer> itr =arr.listIterator();

        while ((itr.hasPrevious())){
            System.out.println(itr.previous());
        }
    }
}
