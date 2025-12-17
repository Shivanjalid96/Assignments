package Assignments;

import java.util.*;

public class Demod1 extends ArrayList<String> {
    public static void main(String[] args) {

        Demod1 obj = new Demod1();

        ArrayList<String>list = new ArrayList<String>();

        list.add("Python");
        list.add("C DSA");
        list.add("Flutter");
        list.add("ML");

        obj.removeRange(0,2);

        System.out.println(list);
    }
}
