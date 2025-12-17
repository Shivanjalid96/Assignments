import java.awt.datatransfer.StringSelection;

public class SwitchStatement {

    public static void main(String[] args) {

        int num = 3;

        System.out.println("before switch");
        switch(num){
            case 1 :
                System.out.println("One");
            case 2:
                System.out.println("Two");
            case 3:
                System.out.println("Three");
        }
        System.out.println("After switch");



        //char not accept in switch


//        char data = 'A';
//        System.out.println("before switch");
//        switch(data){
//            case 'A':
//                System.out.println("A");
//                break;
//            case 65 :
//                System.out.println("65");
//                break;
//            case 'B' :
//                System.out.println("B");
//                break;
//
//            case 66 :
//                System.out.println("66");
//                break;
//            default :
//                System.out.println("In default case");
//                  break;
//                // output : error because duplicates are not accept
        //      }




//       String support in switch

        String friends = "shiv";
        System.out.println("Before Switch");
        switch(friends){
            case "Rahul":
                System.out.println("BMC Software");
                break;
            case "Shiv":
                System.out.println("IBM");
                break;
            case "Badhe":
                System.out.println("Infosys");
                break;
            default:
                System.out.println("In Default Case");
        }
    }



        // Boolean is not accept in switch

//        boolean c = true;
//        System.out.println("Before Switch");
//        switch (c) {
//
//            case true:
//                System.out.println("True");
//                break;
//
//            case false:
//                System.out.println("False");
//                break;
//
//            default:
//        }

         //Duplicate can not accept


//      int x = 50;
//
//      switch(x){
//
//          case 20<=30:
//              System.out.println("20+30");
//              break;
//
//          case 25==25:
//              System.out.println("25+25");
//              break;
//
//          case 50:
//              System.out.println("50");
//              break;
//
//          default:
//              System.out.println("In Default");      // duplicate not accept so error in case  1 & 2
//              break;
//      }

  //  }
}
