package Assignments;

import java.util.*;

public class Demo5 {

    public static void main(String[] args) {

        //ArrayList list = new ArrayList<Demo>();

//        Demo5 obj = new Demo5();
//        list.add(obj);

        ArrayList<String > list = new ArrayList<String>();

        list.add("Python ML");

        list.add("JAVA DSA");
//        list.add(" C DSA");
//        list.add("JAVA DSA");
//        list.add(" C DSA");

        ArrayList<String>list1 =new ArrayList<String>();

        list1.add("OS");
        list1.add("c");

        list1.addAll(1,list);

        System.out.println(list);
        System.out.println(list1);



//        list.clear();
//        System.out.println(list);

       // System.out.println(list.lastIndexOf("JAVA DSA"));

//        String str = new String("Flutter");
//        list.add(str);
//
//        System.out.println(list.indexOf(str));
//        System.out.println(list.indexOf("CPP"));

//        System.out.println(list.isEmpty());
//        System.out.println(list.contains("Python ML"));



    }
}
