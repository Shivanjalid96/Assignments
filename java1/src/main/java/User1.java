import java.util.*;

public class User1 {
    private String name;
    public User1(String name){
        this.name=name;
    }
    public String toString(){
        return name;
    }
}
class Demoo{
    public static void main(String[] args) {

        ArrayList<User1>ll = new ArrayList<>();

        ll.add(new User1("India"));
        ll.add(new User1("China"));
        ll.add(new User1("Bhutan"));
        ll.add(new User1("Indonesia"));

        HashSet<User1>hs = new HashSet<>(ll);

        System.out.println(hs.contains("Bhutan"));

    }

}
