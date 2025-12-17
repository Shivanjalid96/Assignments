package ExceptionHandling;

import java.io.*;

public class Demo10 {
    public static void main(String[] args) {

      //  throw new IOException("Stream Closed");

        throw new RuntimeException(("Stream Closed"));

      //  throw new ArrayIndexOutOfBoundsException("A");
    }
}
