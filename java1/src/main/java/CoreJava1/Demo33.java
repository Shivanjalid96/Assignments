package CoreJava1;

public class Demo33 {

    void fun(int x,int y){   //fun(int,int)
        System.out.println("int-int");
    }
    void fun(int x,float y){    //fun(int,float)
        System.out.println("int-float");
    }
    void fun(float x, int y){   //fun(float,int)
        System.out.println("float,int");
    }
    void fun(float x,float y){     // fun(float,float)
        System.out.println("float-float");
    }

    public static void main(String[] args) {

        Demo33 obj = new Demo33();
        obj.fun(10,20);
        obj.fun(10,20.5f);
        obj.fun(3.5f,56);
        obj.fun(4.5f,6.89f);

        //obj.fun(10.5,4.5);  // Error -not suitable method found for double

        obj.fun('A',10);
    }
}
