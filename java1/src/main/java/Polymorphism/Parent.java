//package Polymorphism;
//
//class  Demod{
//
//}
//class DemoChild extends  Demod{
//
//}
//
//public class Parent {
//    private Object fun(){               //both have same scope
//        return new Object();
//    }
//    Object run(){
//        return new Object();
//    }
//}
//class Child extends Parent{
//
//    private String fun(){           // both have same scope as public,protected,default or not
//        return new String(" Shiv");
//    }
//    DemoChild run(){
//        return new DemoChild();
//
//    }
//}



//package Polymorphism;
//
//class  Demod{
//
//}
//class DemoChild extends  Demod{
//
//}
//
//public class Parent {
//    protected Object fun(){               //both have same scope
//        return new Object();
//    }
//    Object run(){
//        return new Object();
//    }
//}
//class Child extends Parent{
//
//    protected String fun(){           // both have same scope as public,protected,default or not
//        return new String(" Shiv");
//    }
//    DemoChild run(){
//        return new DemoChild();
//
//    }
//}



//package Polymorphism;
//
//class  Demod{
//
//}
//class DemoChild extends  Demod{
//
//}
//
//public class Parent {
//     Object fun(){               //both have same scope
//        return new Object();
//    }
//    Object run(){
//        return new Object();
//    }
//}
//class Child extends Parent{
//
//    String fun(){           // both have same scope as public,protected,default or not
//        return new String(" Shiv");
//    }
//    DemoChild run(){
//        return new DemoChild();
//
//    }
//}



package Polymorphism;

class  Demod{

}
class DemoChild extends  Demod{

}

public class Parent {
    public Object fun(){               //both have same scope
        return new Object();
    }
    Object run(){
        return new Object();
    }
}
class Child extends Parent{

    public String fun(){           // both have same scope as public,protected,default or not
        return new String(" Shiv");
    }
    DemoChild run(){
        return new DemoChild();

    }
}


