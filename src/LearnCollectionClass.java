import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LearnCollectionClass {

    public static void main(String[] args) {

        List<Student> List = new ArrayList<>();

        List.add(new Student("shivanajli",2));
        List.add(new Student("Shiv",4));
        List.add(new Student("Amruta",3));
        List.add(new Student("shivanjali",2));


//        List<Integer> List = new ArrayList<>();
//        List.add(34);
//        List.add(12);
//        List.add(9);
//        List.add(76);
//        List.add(29);
//        List.add(75);

//        System.out.println("min element" + Collections.min(List));
//        System.out.println("max element" + Collections.max(List));
//        System.out.println((Collections.frequency(List, 9)));
//
//        Collections.sort(List, Comparator.reverseOrder());
//        System.out.println(List);
    }
}
