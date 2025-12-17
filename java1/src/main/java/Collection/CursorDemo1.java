package Collection;

import java.util.*;

public class CursorDemo1 {

    public static void main(String[] args) {

        Vector v =new Vector();

        v.addElement(10);
        v.addElement(20);
        v.addElement(30);
        v.addElement(40);
        v.addElement(50);

        Enumeration cursor = v.elements();

        //Iterator cursor = v.iterator();

        while(cursor.hasMoreElements()){

            System.out.println(cursor.nextElement());
        }
    }
}

// 10
//20
//30
//40
//50