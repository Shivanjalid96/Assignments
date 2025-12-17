package Collection;

import java.util.*;

public class HashtableDemo {
    public static void main(String[] args) {

        Hashtable hm = new Hashtable();

        hm.put(18,"Virat");
        hm.put(7,"MSD");
        hm.put(45,"Rohit");
        hm.put(1,"KLRahul");
        hm.put(16,"Pandya");

        System.out.println(hm);
    }
}
//{7=MSD, 18=Virat, 16=Pandya, 1=KLRahul, 45=Rohit}

//{16=Pandya, 1=KLRahul, 18=Virat, 7=MSD, 45=Rohit}  //if HashMap used