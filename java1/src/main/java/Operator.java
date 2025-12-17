@SuppressWarnings("ALL")
public class Operator {
    @SuppressWarnings("LanguageDetectionInspection")
    public static void main(String[] args) {

        //Arithmatic operator
        int x = 5;
        int y = 10;

        System.out.println(x + y);  //15

        // unary operator : ++i pre-increment,--i pre-decrement,i++ post-incre , i-- post-decrement

        int a = 10;
        System.out.println(++a);      //11
        System.out.println(--a);     //10

        // Relational operator

        int b = 8;
        int c = 8;
        System.out.println(b == c);      //true
        System.out.println(b != c);      // false
        System.out.println(b < c);       // false
        System.out.println(b > c);       //false

        //Assignment operator: =,+=,-=,*=,/=.%=

        int e = 10;
        int f = 5;
        System.out.println(e);
        System.out.println(f);
//
        e += f;
        System.out.println(e);       //15
        System.out.println(f);       //5

        e -= f;
        System.out.println(e);      //5
        System.out.println(f);      //5

        // Logical operator : && || !

       boolean g = true;
       boolean h = false;

        System.out.println(g && h);     // false
        System.out.println(g || h);     // true
        System.out.println(!g);;       //false


        //Bitwise operator:



        int j = 10;                   // 1010
        int k = 12;                   // 1100
                        // f0r or    //  1110 = 14  for and 1000 = 8  for xor 0110 = 6

        System.out.println(j | k);          //14
        System.out.println(j & k);         //8
        System.out.println(j ^ k);        //6

        //Eg 2

//
        int m = 8;                // 1000
        int n = 9;               //  1001
                       // for or //  1001 = 9  for & 1000 = 8   for 0001 = 1
        System.out.println(m | n);       //9
        System.out.println(m & n);       //8
        System.out.println(m ^ n);       //1

        int p = 10;
        System.out.println(~p);     //-11
//
        int z = 0b11111111111111111111111111110101;   //  toggle it (~),  0b is a sign bit
//        // if starting 0 it is an octale
//
        System.out.println(z);       //-11

        //Left shift (<<)

        int q = 5;
        System.out.println(q<<2);    //20
        System.out.println(q<<3);     //40


        int d = -5;
        System.out.println(d<<2);     //-20

        //right shift(>>)

        int r = 10;                //0000 1010
        int s = 15;                //0000 1111
        System.out.println(r<<3);      //80
        System.out.println(s>>2);      //3

        // negative

        int t = -2;             //
        int u = 0b11111111111111111111111111111110;
        System.out.println(t>>2);
        System.out.println(u);


 }

}
