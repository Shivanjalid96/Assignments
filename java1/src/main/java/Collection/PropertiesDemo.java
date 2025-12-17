package Collection;

import java.util.*;
import java.io.*;

public class PropertiesDemo {
    public static void main(String[] args)throws IOException{

        Properties p =new Properties();
        FileInputStream fis = new FileInputStream("Friends.properties");
        p.load(fis);

        String str = p.getProperty("Kanha");
        System.out.println(str);

        p.setProperty("Badhe","Microsoft");
        FileOutputStream fos = new FileOutputStream("Friends.property");
        p.store(fos,"Updated by Shiv");
    }
}
