package Polymorphism;
class Demoo{

}
public class Overriding {
    Object fun(){
        return new Object();
    }
}
class Childd extends Overriding{
    String fun(){                              // String refer parent class i.e. object class
        return new String("Shiv");
    }
}
class Clientt{
    public static void main(String[] args) {

    }
}
