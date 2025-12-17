package Collection;

import java.util.*;

public class IteratorMap {
    public static void main(String[] args) {

        HashMap hm = new HashMap();

        hm.put(18,"Virat");
        hm.put(7,"Virat");
        hm.put(45,"Virat");
        hm.put(1,"Virat");
        hm.put(16,"Virat");

        System.out.println(hm);

        Set<Map.Entry> data =hm.entrySet();

        Iterator itr = data.iterator();

        while(itr.hasNext()){

          Map.Entry val = (Map.Entry)itr.next();
            System.out.println(val.getKey() + ":" + val.getValue());

        }
    }
}
