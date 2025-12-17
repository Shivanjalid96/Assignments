package CoreJava1;

public class Outer12 {
    void career() {
        System.out.println("Software Dev");
    }
}
class Childe extends Outer12{

    void career(){
        System.out.println("Youtuber");
    }

}
class Client2{
    public static void main(String[] args) {

        Outer12 obj = new Childe();
        obj.career();
    }
}


