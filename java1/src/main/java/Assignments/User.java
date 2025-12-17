package Assignments;

import java.util.HashSet;
import java.util.LinkedList;

class Demo{
    private String fName;
    public String lName;

    public Demo(String firstName,String lastName){

        this.fName = firstName;
        this.lName =lastName;
    }
    public String toString(){
        return fName+":"+ lName;
    }
}
public class User {
    public static void main(String[] args) {

        LinkedList<Demo> ll = new LinkedList<>();

        ll.add(new Demo("Elon", "Musk"));
        ll.add(new Demo("Tim", "Cook"));
        ll.add(new Demo("Sundar", "Pichai"));
        ll.add(new Demo("Satya", "Nadella"));

        HashSet<Demo> hs = new HashSet<>(ll);

        for (var Demo : hs) {

           // System.out.println(Demo);
        }
        System.out.println(ll.contains(new Demo("Elon","Musk")));
    }

}