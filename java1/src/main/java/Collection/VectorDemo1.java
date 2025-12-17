package Collection;

import java.util.*;

class Demo{

    int x;
    Demo(int x){
        this.x = x;
    }
    int printData(){

       // System.out.println(x);
        return x;
    }
    public String toString(){   //concat and convert to String and then calls printData it calls x print 10

       return printData()+ "";

    }
}
public class VectorDemo1 {

    public static void main(String[] args) {

        Vector<Demo> v = new Vector<Demo>();

        v.addElement(new Demo(10));
        v.addElement(new Demo(20));
        v.addElement(new Demo(30));
        v.addElement(new Demo(40));
        v.addElement(new Demo(50));

       // v.addElement(new Demo(10," Shiv"));  //Error : constructor Demo in class Demo cant be applied to given types

       // v.addElement(new Demo("Shiv"));   // Error : incompatible types : String cant be converted onto int

       // v.addElement(60);    // compileTimeError-incompatible types: int cant be converted to Demo

        System.out.println(v);  //it calls toString

    }
}

// [10, 20, 30, 40, 50]