package Collection;

import java.util.*;

public class HashSetDemo1 {

    public static void main(String[] args) {

        HashSet lang = new HashSet();

        lang.add("Cpp");
        lang.add("React");
        lang.add("Flutter");
        lang.add("SpringBoot");
        lang.add("Java");
        lang.add("Python");
        lang.add("Swift");

        System.out.println(lang);
    }
}

//[Java, Cpp, Flutter, Swift, SpringBoot, React, Python]