package Assignments;
import java.util.*;


class User1 {
    private  String name;

    public User1(String name){
        this.name=name;
    }
    public String toString(){
        return  name;

    }
}
class Demod{
    public static void main(String[] args) {

        ArrayList<User1>ll=new ArrayList<>();

//        ll.add(new User1("India"));
//        ll.add(new User1("China"));
//        ll.add(new User1("Bhutan"));
//        ll.add(new User1("Indonesia"));
//
//
//        String str = new String("India");
//
//        System.out.println(str.equals(ll.get(0).toString()));



        ll.add(new User1("Sun"));
        ll.add(new User1("Earth"));
        ll.add(new User1("Mars"));
        ll.add(new User1("Jupiter"));

        String str = new String("Sun");
        System.out.println(str.equals(ll.get(0)));
    }

}
