package Collection;


import java.util.*;
class Demo1{
    int data;
    Demo1(int data){
        this.data = data;
    }
    public   void finalize(){   // before object delete send notification (in cpp destructor same work)
        System.out.println("In finalize"+data);
    }
    public String toString(){  // toString write to print address
        return data + "";
    }

}

public class WeakMapDemo {
    public static void main(String[] args) {

        HashMap whm = new HashMap();

        Demo obj1 =new Demo(10);
        Demo obj2 =new Demo(20);
        Demo obj3 =new Demo(30);

        whm.put(obj1,"XYZ");
        whm.put(obj2,"Pqr");
        whm.put(obj3,"SRD");

        System.out.println(whm);

        obj1 =null;
        obj3 = null;

        System.gc();

        System.out.println(whm);
    }
}
