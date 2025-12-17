package JavaPractice;

public class OperatorExample {
    public static void main(String[] args) {

        //Arithmetic

        int x= 4;
        int y= 8;
        int sum = x+y;
        int diffrence = x-y;
        int product = x*y;
        int remainder =x% y;

        System.out.println("Arithmetic Operator:");
        System.out.println("Sum :"+ sum);
        System.out.println("Diffrence :" + diffrence);
        System.out.println("Product :" + product);
        System.out.println("Remainder :" + remainder);

        //Relational Operator

        System.out.println("\nRelational Operators");

        System.out.println(x +">" + y + ":" +(x>y));
        System.out.println(x+ "<" + y + ":" +(x>y));
        System.out.println(x+">=" + y + ":" +(x>=y));
        System.out.println(x+"<=" + y + ":" +(x<=y));
        System.out.println(x+"==" + y + ":" +(x==y));
        System.out.println(x+"!=" + y + ":" +(x!=y));

        //Logical Operator

        boolean isTrue =true;
        boolean isFalse=false;

        System.out.println("\nLogical Operator:");
        System.out.println("isTrue && isFalse :" + (isTrue&& isFalse));
        System.out.println("isTrue || isFalse :" + (isTrue || isFalse));
        System.out.println("!isFalse :" + (!isFalse));
        System.out.println("!isTrue :" + (!isTrue));

        //Assignment Operators

        int z = 12;

        System.out.println("\nAssignment Operators:");

        z+=2;
        System.out.println("z+=2:" + z);

        z-=3;
        System.out.println(("z-=3 :" + z));

        z*=3;
        System.out.println("z*=3 :" + z);

        z/=4;
        System.out.println("z/=4 :" + z);

        z%= 5;
        System.out.println("z%= 5 :" + z);

        //Increment & Decrement

        y = 15;

        System.out.println("\nIncrement & Decrement Operator :");
        y++;
        System.out.println("y++ :" +y);

        y--;
        System.out.println("y-- :" + y);
    }
}
