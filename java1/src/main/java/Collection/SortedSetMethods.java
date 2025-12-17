package Collection;

import java.util.*;

public class SortedSetMethods {
    public static void main(String[] args) {

        SortedSet ss = new TreeSet();

        ss.add(30);
        ss.add(70);
        ss.add(40);
        ss.add(10);
        ss.add(60);
        ss.add(50);
        ss.add(20);

        System.out.println(ss); //[10, 20, 30, 40, 50, 60, 70]

        //subSet(E,E)
        System.out.println(ss.subSet(20,60));  //[20, 30, 40, 50]

        //headSet(E)
        System.out.println(ss.headSet(50));  // [10, 20, 30, 40]  //before 50

        //tailSet(E)
        System.out.println(ss.tailSet(50)); // [50, 60, 70]

        //first()
        System.out.println(ss.first());  //10

        //last()
        System.out.println(ss.last());  //70

    }
}

//[10, 20, 30, 40, 50, 60, 70]
//[20, 30, 40, 50]
//[10, 20, 30, 40]
//[50, 60, 70]
//10
//70