package ExceptionHandling;

import java.io.*;

//public class FileNotFoundDemo {
//    public static void main(String[] args)throws FileNotFoundException,IOException{
//
//        File fobj = new File("anc.txt");
//
//        FileReader fr = new FileReader(fobj);
//
//        System.out.println(fr.read());
//    }
//}

public class FileNotFoundDemo {
    public static void main(String[] args)throws IOException {

        File fobj = new File("anc.txt");

        FileReader fr = new FileReader(fobj);

        int ch;

        while((ch = fr.read()) != -1)
                     System.out.println((char)ch);  // typecast in char

        System.out.println();


    }
}