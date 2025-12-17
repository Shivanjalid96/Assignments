package Collection;

import java.util.*;
class CustomString implements Comparable<CustomString>{

    String str = null;
    CustomString(String str){

        this.str =str;
    }
    public int compareTo(CustomString obj){
        return  -(str.compareTo(obj.str));
    }
    public String toString(){
        return str;
    }

        }
public class SortedDemo1 {
    public static void main(String[] args) {

        TreeSet t = new TreeSet();

        t.add(new CustomString("Kanha"));
        t.add(new CustomString("Ashish"));
        t.add(new CustomString("Rahul"));
        t.add(new CustomString("Shashi"));
        t.add(new CustomString("Badhe"));

        System.out.println(t);
    }

    // [Shashi, Rahul, Kanha, Badhe, Ashish]
}
