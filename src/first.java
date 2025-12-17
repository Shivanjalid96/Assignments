/*This is my first java program.
To disply a message.
Author: DreamTech team
version: v1.0
project title: Dream Project
 */

class First
{


    public static void addition(int x, int y)
    {
        int z = x+y;
        System.out.println(z);
    }

    //entrypoint
    public static void main(String args[])
    {
        int num1=90;
        int num2=40;
        int x=20, y=50;
        addition(40,50);
        substraction(num1,num2);
        multiplication(num1,num2);

    }

    public static void substraction(int num1, int num2)
    {
        int z = num1-num2;
        System.out.println(z);
    }

   public static void multiplication(int num1, int num2)
   {
        int z = num1*num2;
        System.out.println(z);

   }
}


