package Assignments;

import java.util.LinkedList;

public class DemoLL {
    public static void main(String[] args) {

        LinkedList<String> LL = new LinkedList<>();

        LL.add("C");
        LL.add("Cpp");
        LL.add("Java");
        LL.add("Python");

        System.out.println(LL);

        LL.addFirst("OS");
        System.out.println("LL");
    }
}
