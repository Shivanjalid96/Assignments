package BasicWhilePractice;

public class RealTimeLoopEg {
    public static void main(String[] args) {

        System.out.println("Select Order From Menu: ");
        System.out.println("Noodles");
        System.out.println("Manchurian");
        System.out.println("Fried Rice");
        System.out.println("Soup");
        System.out.println("DryManchurian");

        int userChoice= 2;

        switch (userChoice){
            case 1:
                System.out.println("Enjoying Noodles");
                break;
            case 2:
                System.out.println(" Your Order: Enjoying Manchurian");
                break;
            case 3:
                    System.out.println("Enjoying FriedRice");
                    break;
            case 4:
                System.out.println("Enjoying soup");
                break;
            case 5:
                System.out.println("Your Order: Enjoying DryManchurian");
            break;
            default:
                System.out.println(" No Order : Please order ");
                break;
        }

    }

}
