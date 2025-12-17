package Assignments;

import java.util.*;

public class ArrayListDemo {

//        static void
//        printFill(ArrayList<Float>farr ){
//
//            farr.add(4f);
//            farr.add(5f);
//
//            System.out.println(farr.get(1));
//        }
//
//    public static void main(String[] args) {
//
//            ArrayList<Float> lInt =new ArrayList<>(10);
//
//            printFill(lInt);
//    }

    static void
    printFill(ArrayList<StringBuffer>sArr){

        System.out.println(sArr.get(1));
    }

    public static void main(String[] args) {

        ArrayList<StringBuffer> list = new ArrayList<>(10);

        StringBuffer sb1 = new StringBuffer("Hello");
        StringBuffer sb2 = new StringBuffer("World");

        list.add(sb1);
        list.add(sb2);

        printFill(list);
    }
    }

