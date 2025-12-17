package CoreJava1;

public class Constructor {
    Constructor(int x){
        System.out.println("In Constructor");
    }
 void fun(){

 }

    public static void main(String[] args) {

        System.out.println("start main");
        Constructor obj =new Constructor(10);
        System.out.println("End main");
}
}