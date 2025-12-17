package Collection;

import java.util.ArrayList;

public class ForEachDemo1 {

    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<String>();

        al.add("Shiv");
        al.add("Kanha");
        al.add("Shashi");
        al.add("Rahul");
        al.add("Om");

        System.out.println(al);

        for(String x : al){

            System.out.println(x);
        }
    }
}
