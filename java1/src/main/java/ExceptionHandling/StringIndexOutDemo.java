package ExceptionHandling;

public class StringIndexOutDemo {

    public static void main(String[] args) {

        String strArr[] = {"Kanha","Shiv","om"};

        System.out.println(strArr[0].charAt(2));
        System.out.println(strArr[1].charAt(5));   //String not found
    }
}
