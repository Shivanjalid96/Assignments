package CoreJava1;

public class Parenta {
    void marry(String str){
        System.out.println("Alia Bhatt");
    }
}
class Childa extends Parenta{
    void marry(String str){
        System.out.println("Kriti Sanon");
    }
}
class Clienta{

    public static void main(String[] args) {

        Childa obj1 = new Childa();

        obj1.marry("Kriti");

        Parenta obj = new Parenta();

        obj.marry("Kriti Sanon");
        obj.marry("Alia");
    }
}