package Collection;

import java.util.*;

public class CursorDemo3 {

    public static void main(String[] args) {

        Vector v = new Vector();

        v.addElement("Kanha");
        v.addElement(10);
        v.addElement("Shiv");
        v.addElement("Rahul");

        ListIterator cursor = v.listIterator();

        while(cursor.hasNext()){

            System.out.println(cursor.next());
        }
        while(cursor.hasPrevious()){
            System.out.println(cursor.previous());
        }
    }
}

//Kanha
//10
//Shiv
//Rahul
//Rahul
//Shiv
//10
//Kanha