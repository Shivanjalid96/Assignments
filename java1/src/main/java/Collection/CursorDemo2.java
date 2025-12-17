package Collection;

import java.util.*;

public class CursorDemo2 {
    public static void main(String[] args) {

        Vector v = new Vector();

        v.addElement(10);
        v.addElement("Shiv");
       // v.addElement(10);
        v.addElement("Kanha");
        v.addElement("Rahul");
        v.addElement("Shiv");
        v.addElement("Om");

        System.out.println(v);

        Iterator cursor = v.iterator();

        while(cursor.hasNext()){

            if ("Shiv" == cursor.next())
                cursor.remove();
        }
        System.out.println(v);
    }
}

//  [10,Shiv, Kanha, Rahul, Shiv, Om]
//[10,Kanha, Rahul, Om]