package CoreJava1;


public class Operators {

//Que - 1 :- Write a Program to perform basic arithmetic operations on two numbers
//   Perform addition,subtraction,multiplication,and Division

//    public static void main(String[] args) {
//        int a = 1090;
//        int b = 1010;
//
//        System.out.println("Addition:"+(a+b));
//        System.out.println("Subtraction:"+(a-b));
//        System.out.println("Multiplication:"+(a*b));
//        System.out.println("Division(1090/2"+(a/2));
//        System.out.println("Division 1090/1010:"+(a/b));
//        System.out.println("Division 1090%1010: "+(a%b));
//    }


//Que 2: Write a program to compare two numbers using relational operators
// Compare whether the first number is greater than,less than,equal to,
// not equal to,greater than or equal to,less than or equal to the second number

//    public static void main(String[] args) {
//        int num1 = 9118;
//        int num2 = 9981;
//
//        System.out.println(num1>num2); //f
//        System.out.println(num2>num1);  //t
//
//        System.out.println(num1<num2);  //t
//        System.out.println(num2<num1); //f
//
//        System.out.println(num1==num2); //f
//        System.out.println(num1!=num2);//t
//
//        System.out.println(num1<=num2);  //t
//        System.out.println(num2<=num2);  //t
//
//        System.out.println(num1>=num2);  //f
//        System.out.println(num2>=num1);  //t
//    }



// Que 3 :-   Convert the given number in binary format where you have to first convert
// the number in binary using pen paper and then check whether the given number is
// the correct binary of the given number or not using code

//    public static void main(String[] args) {
//        int num3 = 105;
//        int num4 = 0b01101001;         //64 32 16 8 4 2 1
//                                      // 1   1  0 1 0 0 1
//                                      //  105
//
//        System.out.println(num3);  //105
//        System.out.println(num4);  //105
//    }



//Que 4:- Write a Program to demostrate logical operators
    //  Perform logical AND, logical OR, and logical NOT,
   // operations on the given boolean values

//    public static void main(String[] args) {
//        boolean val1 = true;            // AND Gate (&&) - both true then true otherwise false
//        boolean val2 = true;            // OR Gate (||) - if one true then true otherwise false
//                                        // NOT Gate (!) -  if T then F,   if F then T
//        boolean val3 = false;           // XOR Gate (^) -  if both same then F otherwise T
//        boolean val4 = false;
//
//        System.out.println(val1 && val2);  // t
//        System.out.println(val2 && val3); // f
//
//        System.out.println(!val3 && val4);  //f
//
//        System.out.println(val4 ||val3);  // f
//        System.out.println(!val2 || val3); // f
//
//        System.out.println(!val4); //t
//        System.out.println(!val4 || val2 || val3 || val4); // t
//    }



//Que5 : -     Write a program to perform bitwise operations on two integers. You program shhould :
//               Perform bitwise AND,bitwise OR, bitwise XOR,left Shift (<<),right shift(>>) operations on numbers

//    public static void main(String[] args) {
//
//        int num7 = 8;              //1000
//        int num8 = 10;            // 1010
//    //                         &  -  1000 = 8
//    //                         |  -  1010
//        System.out.println(num7 & num8);  //8
//        System.out.println(num7 | num8);  //10
//
//        int tempnum =num8 &num7;
//        System.out.println(tempnum);   //8
//
//        System.out.println(num7/num8);   //0
//        System.out.println(num8/num7);   // 1
//
//        int val = num7^num8;
//        System.out.println(val);   //2
//
//        System.out.println(num8^num7);   //2
//
//        System.out.println(num7<<2);   //32
//        System.out.println(num8>>2);  //2
//    }



//Que6 - write a program to demostrate varius assignments operators
//       Initialize two variables with numeric values
//       Use compund assignment operators like +=,-+,*=,/=,%= to  modify the values of the variables
//
//    public static void main(String[] args) {
//        int a = 80;
//        int b = 25;
//
//        a+= b;
//        b+=5;
//
//        System.out.println(a);
//        System.out.println(b);
//
//        a-=15;
//        b*=2;
//
//        a/=b;
//        System.out.println(a);
//        b%=a;
//        System.out.println(b);
//    }




//Que 7 : What is the output of given code

//    public static void main(String[] args) {
//        int n = 100;
//        n--;
//
//        System.out.println(n<<1);
//        n=n>>>1;
//        n+=3;
//        System.out.println(n);

//    }



//Eg8
//Que 8 a : - what will be the output demostrate in your notebook

//    public static void main(String[] args) {
//        int x = 15;
//        int y = 35;
//
//        System.out.println(x & y); //3
//        System.out.println(x | y);  //43
//    }

// Que:   8 b

//    public static void main(String[] args) {
//        int x = 10;
//        int y = 11;
//
//        System.out.println((++x>=y)&&(x<++y));
//        System.out.println(x);   //11
//        System.out.println(y);   //12
//    }




//Que 9 : what will be the output demostrate in your notebook
// a

//    public static void main(String[] args) {
//        System.out.println(25^6);   //31
//    }

//  Q9 b

//    public static void main(String[] args) {
//
//        System.out.println(9>>>1);   //4      // right shift 1 of 1001 to 0100 is 4
//    }



//Que 10 : find output

//    public static void main(String[] args) {
//
//        int num1 =8;      // left shift * 2  8* 2=16
//        int num2 = 3;                     // 16*2 = 32
//        int num3 = num1<<num2;            // 32*2= 64
//
//        System.out.println(num3);        //64
//    }

//    Que 11 : Write the program to differentiate between >> and << using your own integer values
//   whatever your output is, that must be elaborated in notebook

//    public static void main(String[] args) {
//
//        int x = 56;
//        System.out.println(x >> 5);     //1           56/ 2^5=32  = 56/32=1
//        System.out.println(x << 5);    // 1792       56*32 = 1792
//
//    }

//Que 12 : Write a program where you need to use the concepts you learned in operators topic.

//    public static void main(String[] args) {
//        //Arithmetic operators
//        int num1 = 10;
//        int num2 = 5;
//
//        int sum = num1 + num2;
//        int difference = num1 - num2;
//        int product = num1* num2;
//        int division = num1/ num2;
//        int remainder = num1 % num2;
//
//        System.out.println("Arithmetic Operators:");
//        System.out.println("sum:"+sum);
//        System.out.println("Difference:"+difference);
//        System.out.println("Product:"+product);
//        System.out.println("Division:"+division);
//        System.out.println("remainder:"+remainder);
//
//        //Relational Operators
//
//        System.out.println("\nRelational Operators:");
//        System.out.println(num1 + " > " + num2 + " : " + (num1 > num1));
//        System.out.println(num1 + " < " + num2 + " : " + (num1 < num2));
//        System.out.println(num1 + ">=" + num2 + " : " + (num1 >= num2));
//        System.out.println(num1 + " <=" + num2 + " : " + (num1<= num2));
//        System.out.println(num1 + " ==" + num2 + " : " + (num1 == num2));
//        System.out.println(num1 + " !=" + num2 + ": " + (num1 != num2));
//
//        //Logical Operators
//
//        boolean isTrue = true;
//        boolean isFalse = false;
//
//        System.out.println("\nLogical Operators:");
//        System.out.println(("isTrue && isFalse: "+ (isTrue && isFalse)));
//        System.out.println(("isTrue || isFalse: "+ (isTrue || isFalse)));
//        System.out.println("!isFalse:" + !isFalse );
//
//
//
//        //Assignment operators
//
//        int x = 10;
//
//        System.out.println("\nAssignment Operators:");
//
//        x+=5;
//        System.out.println("x += 5: " +    x);   //10 +5 = 15
//
//        x -= 3;
//        System.out.println("x = x - 3: " + x);    // 15-3 = 12
//
//        x*= 2;
//        System.out.println("x = x*2: " + x);    // 12* 2 = 24
//
//        x /= 4;
//        System.out.println("x/4:" + " " + x);     // 24 / 4 = 6
//
//        x %= 2;
//        System.out.println("x %= 2 : " + x);
//
//
//
//        //Increment and Decrement operators
//
//        int y =5;
//        System.out.println("\nIncrement and Decrement Operators:");
//
//        y++;
//        System.out.println("y++ : " + y);
//        y--;
//        System.out.println("y-- : " + y);
//    }



// Que 13 : If x = 19
//    1 : x++ + x++
//    2 : ++x + x++ + ++x

//    public static void main(String[] args) {
//        int x =19;
//        System.out.println(x++ + x++);    // 19 +20 = 39 ( x=21)  check pre or de increment
//        System.out.println(++x + ++x);    // 22 +23 = 45 ( x =23)
//        System.out.println(++x + x++ + ++x);    // 24 + 24 + 26 = 74 (x= 26)
//        System.out.println(++x + ++x + ++x);    // 27 + 28 + 29 = 84 (x= 29)
//
//    }




// Que 14 : If  x =14   and
//              y = 22

//           1:  ++x + y++
//           2:  x++ + ++y + ++x + ++x
//           3:  y++ + ++x + ++x

//    public static void main(String[] args) {
//        int x =14;
//        int y =22;
//
//        System.out.println(++x + y++);               // (1 5+ 22) = 37     ( x = 15, y = 23)
//        System.out.println(x++ + ++y + ++x + ++x);   // (16x + 24y + 17x + 18x) = 75     (x =18, y =24)
//        System.out.println(y++ + ++x + ++x);         // (24y + 19x + 20x) = 63    (x= 20, y = 24)
//    }



//Que 15 : Write real time example which uses 5 different operators
//         If x = 0
//     1 : ++x + ++x + ++x
//     2 : x++ + x++ + x++ + x++

//For Calculator

    public static void main(String[] args) {

        int num1 =10;
        int num2 = 20;

        int add = num1 + num2;
        int sub = num1 - num2;
        long mul = num1 * num2;
        double div = num1 / num2;
        num2 += 20;

        System.out.println("Addition: " + add);
        System.out.println("Subtraction : " + sub);
        System.out.println("Multiplication : " + mul);
        System.out.println("Division : " + div);
        System.out.println("Shorthand(+=) : "  + num2);

        int x =0 ;

        System.out.println( ++x + ++x + ++x + ++x);    // 1+2+3+4 = 10
        System.out.println(x++ + x++ + x++ + x++);    //  4+5+6+7 = 22

    }
}
