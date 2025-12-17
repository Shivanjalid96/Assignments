// 48 - Parametrised Anonymous Inner class

package CoreJava1;

class Parent21{

 void marry(){
     System.out.println("Alia Bhatt");
 }
}
class Child21 extends Parent21{

 void marry(){
     System.out.println("Disha Patni");
 }
}
public class Demo21 {

    void fun(Parent21 obj){

        obj.marry();
        //System.out.println("In fun -Parent");
    }
    void fun(Child21 obj){

        obj.marry();
       // System.out.println("In fun -Child");
    }
}
class Outersr{

    public static void main(String[] args) {

        Demo21 obj = new Demo21();

        obj.fun(new Parent21(){         // Anonymous inner class - in this class which write as function argument
            // which goes onward and convert into Parameter so ,it is called parametrised  Anonymous Inner class


        });                              // Alia Bhatt


        obj.fun(new Child21());         // Disha Patni
    }
}
