//package ExceptionHandling;
//
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//
//public class Demo13 {
//    public static void main(String[] args) {
//
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        int x = 0;
//        int y = 0;
//
//
//        try{
//
//            x = Integer.parseInt(br.readLine());
//            y = Integer.parseInt(br.readLine());
//            Thread.sleep(5000);
//            System.out.println(x/y);
//
//        }catch(IOExceptionDemo ioe){
//
//            System.out.println("IOException Block");
//        }catch(NumberFormatException nfe){
//
//            System.out.println("NumberFormatException Block");
//        }catch(ArithmeticException ae){
//
//            System.out.println("Arithmetic Exception Block");
//        }catch(InterruptedException ie){
//
//            System.out.println("Interrupt Block");
//        }
//    }
//}
