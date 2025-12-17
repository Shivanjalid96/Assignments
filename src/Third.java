import java.util.Scanner;

public class Third
{
    public static void main(String args[])
    {
//        String name = "Shivanjali";
//        System.out.println(name);

     /*Data types:
        1)  Primitive dat types:
     int(4byte)
     char(2byte)
     float(4byte)
     boolean(1 bit)
     double(8 byte)
     Byte(1 byte)
     String ( byte)

        2) Non Primitive data type:
     short (2 byte)
     long (8 byte)
      */
        int s =29;
        float r = 25.55f;
        boolean isAdult = false;
        byte u = -56;
        double d = 45.1245461d;
        char grade = 'S';
        System.out.println(s);
        System.out.println(r);
        System.out.println(isAdult);
        System.out.println(u);
        System.out.println(d);
        System.out.println(grade);

        /* Operators in java
        types of operators
       1)  Arithmatic operator ( +, -, *, /, %)
       2) Assignment operator ( +=, -=)
       3) Logical operator  ( && || !)
       4) comparison (Relational) operator  (>, <, <=, >=  =!)
       5) Uranary
         */

        int num1 = 25 ;
        int num2 = 29;
        int num3 = 12;
        int num4 = 30;
//        num1 += 3;
//        num2 -= 2;
//        num3 *= 2;
//        num4 /= 2;

//        Logical Operator:

        System.out.println("(num1 > num2) && (num2 > 0): " + ((num1 > num2) && (num1 > 0)));
        System.out.println("(num2 < num4) || (num4 >1): " + ((num3 < num4) || (num3 < 1)));
        System.out.println((num1 < num2) || (num2 < 1));

//        Assignment operator - (=)

        num1 = num2 + 3;

        System.out.println("value of num1: " +num1);

//        Relational / Comparison Operator :

        System.out.print("Is value of num1 equal to num2? :");
        System.out.println((num1 == num2));

        System.out.println(num1 < num2);
        System.out.println(num1 > num2);
        System.out.println(num1 <= num2);
        System.out.println(num1 >= num2);
        System.out.println(num1 != num2);

//Arithmatic operator:

        System.out.print("The value of num1 + num2 is :");
        System.out.println(num1 + num2);

        System.out.print("The value of num1 - num2 is :");
        System.out.println(num1 - num2);

        System.out.print("The value of num1 * num2 is :");
        System.out.println(num1 * num2);

        System.out.print("The value of num1 / num2 is :");
        System.out.println(num1 / num2);

        System.out.print("The value of num1 % num2 is :");
        System.out.println(num1 % num2);

//      Increment/ Decrement operator  :

        System.out.println(num1++);
        System.out.println(num1--);
        System.out.println(++num2);
        System.out.println(--num1);
        System.out.println(num3--);
        System.out.println(num4++);
        System.out.println(++num3);
        System.out.println(--num4);

        /*
        Comparison Operators
        1. ==  :  checks for quality of two values
        2. !=  :  checks if two values are not equal
        3. <   :
        4. >   :
        5. <=  :
        6. >=  :

       * Logical Operator
       1. && - Logical and Operator : returns only true If both statements are true
       2. || - Loical or Operator  :  returns true if any one condition is true
       3. ! - Logical Not  :  reverse the Result
         */
        // Taking user input in java
        Scanner scan = new Scanner(System.in);
       // System.out.println(" Enter input");

        System.out.println("Enter Age");
        int age = scan.nextInt();

        //If -else conditionals
        if (age > 20) {
            System.out.println("You are not a kid");
        }
        else if(age>5){
            System.out.println("You are an adult");
        }
        else{
            System.out.println("You are not a kid");
        }

        // Switch statements
//        switch (age){
//            case 12:
//                System.out.println("You are 12 years old");
//                break;
//            case 56:
//                System.out.println("You are 56 years old");
//
//            case 22:
//                System.out.println("You are 22 years old");
//            default:
//                System.out.println("You did not match any of the cases");
//        }

        //  quiz : print sunday to saturday based on numbers 1 to 7 typed by the user

        //Loops
        int i =0;
        while(i<100) {
            System.out.println(i);
            i += 5;
        }

        //String input = scan.nextLine();
        /*nextline  - used for complete sentense
         */
//        System.out.println(input);

     /*
     String Methods
        Escape Sequence Characters
      */
        String name= "Shivanjali";
        String channel = "CodewithShiv";
        System.out.println(name);
        System.out.println(name.length());
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name + " from\" " + channel);
        System.out.println(name + " from\\ " + channel);
        System.out.println(name + " from\t " + channel);
        System.out.println(name + " from\' " + channel);
        System.out.println(name + " from\n " + channel);

        System.out.println(name.contains("Shiv"));
        System.out.println(name.charAt(2));
        System.out.println(name.endsWith("li"));
        System.out.println(name.indexOf("jali"));
        System.out.println(name.indexOf("S"));

        int numb1 = 4, numb2 = 7;
        System.out.println(Math.max(numb1, numb2));
        System.out.println(Math.min(numb1, numb2));
        System.out.println(Math.sqrt(36));
        System.out.println(Math.abs(-36));
        System.out.println(Math.abs(6));
        System.out.println(Math.random());
        System.out.println(4+(8-4)*Math.random());
        System.out.println(25+(29-3)*Math.random());
    }
}
