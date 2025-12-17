package Multithreading;
//
//public class ThreadDemo  {
//
//    static void fun()throws InterruptedException{
//
//        System.out.println("In fun");
//
//        for(int i = 0; i<5; i++){
//            System.out.println("In fun");
//            Thread.sleep(2000);
//        }
//    }
//
//    public static void main(String[] args)throws InterruptedException {
//
//        System.out.println("Start Main");
//        fun();
//        System.out.println("End Main");
//    }
//}



//class ThreadDemo extends Thread {
//
//    public void run(){
//        System.out.println(Thread.currentThread().getName());
//        for(int i = 0; i<5; i++){
//            System.out.println("In run");
//        }
//    }
//    public static void main(String[] args)throws InterruptedException {
//
//        System.out.println(Thread.currentThread().getName());
//        ThreadDemo t1 = new ThreadDemo();
//        t1.start();
//
//        Thread.sleep(2000);
//
//        System.out.println(Thread.currentThread().getName());
//        for(int i = 0; i<5; i++){
//            System.out.println("In main");
//        }
//    }
//}


//Output:
//       main
// Thread-0
//In run
//In run
//In run
//In run
//In run
//main
//In main
//In main
//In main
//In main
//In main
//
//Process finished with exit code 0



//class ThreadDemo extends Thread {
//
//    public void run(){
//
//        System.out.println(Thread.currentThread().getName());
//        for(int i = 0; i<5; i++){
//            System.out.println("In run");
//        }
//    }
//    public static void main(String[] args)throws InterruptedException {
//
//        System.out.println(Thread.currentThread().getName());
//        ThreadDemo t1 = new ThreadDemo();
//        t1.start();
//        for(int i =0; i<50; i++){
//            System.out.println("Before Sleep");
//        }
//
//       // Thread.sleep(2000);
//
//       // System.out.println(Thread.currentThread().getName());
//        for(int i = 0; i<5; i++){
//            System.out.println("In main");
//        }
//    }
//}

// Output :
// "C:\Program Files\Java\openlogic-openjdk-17.0.13+11-windows-x64\bin\java.exe" "-javaagent:C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2024.1.3\lib\idea_rt.jar=51682:C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2024.1.3\bin" -Dfile.encoding=UTF-8 -classpath C:\Users\hp\IdeaProjects\Demo\java1\target\classes Multithreading.ThreadDemo
//main
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//Before Sleep
//In main
//In main
//In main
//In main
//In main
//Thread-0
//In run
//In run
//In run
//In run
//In run
//
//Process finished with exit code 0


class ThreadDemo extends Thread{

    public static void main(String[] args) {


        ThreadDemo t1 = new ThreadDemo();

        t1.start();
    }
}
