package JavaPractice;

public class LogicalOperatorDemo {
    public static void main(String[] args) {

        boolean x = true;
        boolean y = true;

        int p = 10;
        int q = 20;


        System.out.println((x) && (y));
        System.out.println(x||y);
        System.out.println(x!=y);
        System.out.println(x^y);

        System.out.println((p>q) &&(p<q) );
        System.out.println((p>q)||(p>q));
        System.out.println((p>q)!=(p>q));
        System.out.println((p>q)^(p>q));

    }
}
// true
//true
//false
//false
//false
//false
//false
//false