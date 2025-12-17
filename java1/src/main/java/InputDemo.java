public class InputDemo {
    void fun() {      //Non static method
        System.out.println(" In fun method");

    }

    void gun(){
        System.out.println("IN gun method");
    }

    static void run() {
        System.out.println("In run method");
    }
//public class InputDemo {

    public static void main(String[] args) {

        System.out.println(" In main method");
        run();

        // Create object
        InputDemo obj = new InputDemo();
        obj.fun();
    }
}
//