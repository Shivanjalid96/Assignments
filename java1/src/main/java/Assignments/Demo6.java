package Assignments;

import java.util.*;

public class Demo6 extends ArrayList<String> {

    public static void main(String[] args) {

        Demo6 list = new Demo6();

        list.add("Python ML");
        list.add("JAVA DSA");
        list.add("c DSA");
        list.add("Flutter ");
        list.add("ML ");

        ArrayList<String> list1 =new ArrayList<String>(10);

        list1.add("Jypyter");
        list1.add("SpringBoot");
        list1.add("angular js");

//        list1.removeAll(list);
//
//        System.out.println(list);
//        System.out.println(list1);

        boolean temp = list1.add("SpringBoot");
        System.out.println(list1);
        System.out.println(temp);

    }


}
