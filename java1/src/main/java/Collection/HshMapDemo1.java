package Collection;

import java.util.*;

public class HshMapDemo1 {

    public static void main(String[] args) {

        HashMap hm = new HashMap();

        Demo obj1 = new Demo(10);
        Demo obj2 = new Demo(20);
        Demo obj3 = new Demo(30);
        Demo obj4 = new Demo(40);

        hm.put(obj1,"First");
        hm.put(obj2,"Second");
        hm.put(obj3,"Third");

        System.out.println(hm);
    }
}
