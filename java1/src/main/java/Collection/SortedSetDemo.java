package Collection;

import java.util.*;

public class SortedSetDemo {
    public static void main(String[] args) {

        SortedSet ss = new TreeSet();

       // ss.add(10);  //ClassCastException -
        ss.add("Kanha");
        ss.add("Rahul");
        ss.add("Ashish");
        ss.add("Badhe");
        ss.add("Rahul");
        ss.add("Shashi");

        System.out.println(ss);
    }
}
// [Ashish, Badhe, Kanha, Rahul, Shashi]