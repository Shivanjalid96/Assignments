package Assignments;

import java.util.HashMap;
import java.util.*;

public class Demo2 {

    public static void main(String[] args) {

        Map<Integer,String> map =new HashMap<Integer,String>();

        map.put(1,"Porsche");
        map.put(2,"Mercedes");
        map.put(3,"Audi");
        map.put(2,"BMW");
        map.put(5,"Jaguar");

       // map.putIfAbsent(4,"Volvo");

        map.remove(4);

        System.out.println(map);
    }
}
