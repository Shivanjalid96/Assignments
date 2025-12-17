package Polymorphism;
interface Parent2 {
    public void career();
    public void marry();
}
class Child2 implements Parent2 {
    public void career(){
        System.out.println("Reel Star");
    }
   public  void marry()
    {
        System.out.println(" Friend");
    }
}
class Client3{
    public static void main(String[] args) {

        Parent2 obj = new Child2();
        obj.marry();
        obj.career();
    }
}
