package ExceptionHandling;

public class IODemo {
    public static void main(String[] args) {

        int arr[] = {10,20,30};
        System.out.println(arr[3]);

        throw new ArrayIndexOutOfBoundsException();
    }
}


// Output:

// Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
//	at ExceptionHandling.IODemo.main(IODemo.java:7)
//
//Process finished with exit code 1
