package CoreJava1;

class Parent32{
    void marry(){
        System.out.println("Alia Bhatt");
    }

}

public class Demo32 {
    void fun(Parent32 obj){
        obj.marry();

    }
//    void fun(Child obj){
//        //obj.marry();
//
//    }
}
class Outer5s{
    public static void main(String[] args) {

        Demo32 obj = new Demo32();
        obj.fun(new Parent32(){



        //Parent32 p = new Parent32(){

            void marry(){
                System.out.println("Deepika");
            }

        });
        //obj.fun(p);

    }

}