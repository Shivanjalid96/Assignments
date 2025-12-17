package ExceptionHandling;

// Array IndexOutOfBound

public class IndexOutOfBoundExceptionDemo {

    public static void main(String[] args) {

        String strArr[] = { "Kanha","Shiv","Om"};

        System.out.println(strArr[0]);
        System.out.println(strArr[3]); // not index found
    }
}
