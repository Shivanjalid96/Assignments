package Polymorphism;

interface Demo5 {
    static public void burger(){
        System.out.println("Making Burger");
    }
   default public void fries(){
        System.out.println ("Making fries");
    }
     void revenue();
}
class SihngadAcd implements Demo5{
     static public void burger(){
        System.out.println("Making Burger Sihngad");
    }
    public void revenue(){
        System.out.println("1Cr");
    }
}
class DhayriMacD implements Demo5{
    public void revenue(){
        System.out.println("1.5Cr");
    }
}
class PetrolMacD {
    public void revenue(){
        System.out.println("2Cr");
    }
}
class Client4{
    public static void main(String[] args) {

        Demo5 obj = new SihngadAcd();
       // obj.burger();
    }
}