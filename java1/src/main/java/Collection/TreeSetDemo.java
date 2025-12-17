package Collection;

import java.util.*;

public class TreeSetDemo {
    public static void main(String[] args) {

        TreeSet ts = new TreeSet();

        ts.add(20);
        ts.add(40);
        ts.add(10);
        ts.add(30);

        System.out.println(ts);
    }
}
//[10, 20, 30, 40]