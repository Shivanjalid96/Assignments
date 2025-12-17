package CoreJava1;
// Override : if Parent has method and child have same method then call child method

public class Parent11 {
    void marry(){
        System.out.println("Alia Bhatt");
    }
}
class Child11 extends Parent11{
    void marry(){
        System.out.println("Disha Patni");
    }
}
class Client6{
    public static void main(String[] args) {

        Parent11 obj = new Child11();
        obj.marry();
    }
}
