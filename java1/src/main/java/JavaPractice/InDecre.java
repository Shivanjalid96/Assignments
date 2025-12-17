package JavaPractice;

public class InDecre {
    public static void main(String[] args) {

        int x = 25;
        System.out.println(x++ + x++);  //51 :25+26=51

        System.out.println((++x + x++ + ++x));  //86 : 28+28+30=86

// que 14

        int p = 6, q = 9;

        System.out.println((++p + q++));  // 7+10 = 16

        System.out.println(p++ + ++q + ++p + ++p); // 7+11+9+10 =37

        System.out.println(q++ + ++p + ++p);  // 11+11+12= 34
    }
}
