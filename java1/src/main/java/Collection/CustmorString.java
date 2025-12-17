package Collection;

import java.util.*;

public class CustmorString  {

    String str = null;
    CustmorString(String str){
        this.str =str;
    }
}
class SortedDemo{
    public static void main(String[] args) {

        TreeSet t = new TreeSet();

        t.add("Kanha");
        t.add("Ashish");
        t.add("Rahul");
        t.add("Badhe");
        t.add("Rahul");
        t.add("Shashi");

        System.out.println(t.descendingSet());
    }
}
