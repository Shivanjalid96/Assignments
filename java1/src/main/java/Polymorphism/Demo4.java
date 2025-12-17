package Polymorphism;

interface Demo4 {

   default public  void burger(){
        System.out.println("Making Burger");
    }
    default public void fries(){
        System.out.println("Making fries");
    }
    void revenue();
}

class SihngadMAcD implements Demo4{

//     public void burger(){
//        System.out.println("Making Burger");
//    }
//    public void fries(){
//        System.out.println("Making Burger");
//    }
    public void revenue(){
        System.out.println("1Cr");
    }
}

class DhayriMAcD implements Demo4{

//   public  void burger(){
//        System.out.println("Making Burger");
//    }
//    public void fries(){
//        System.out.println("Making Burger");
//    }
    public void revenue(){
        System.out.println("1.5Cr");
    }
}

class PetrolMAcD implements Demo4{

//    public void burger(){
//        System.out.println("Making Burger");
//    }
//    public void fries(){
//        System.out.println("Making Burger");
//    }
    public void revenue(){
        System.out.println("2Cr");
    }

    public static void main(String[] args) {


  }
}