package Assignments;

import java.util.*;

public class DemoList {

    public static void main(String[] args) {

        List<String>list = new ArrayList<>();

        list.add("Hello");
        list.add("Coders");
        list.add("CPP");

        List<String >list1 = new LinkedList<>();

        list1.add("C");
        list1.add("CPP");
        list1.add("Java");

        list1.retainAll(list);

        System.out.println(list1);

    }
}
