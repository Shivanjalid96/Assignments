package IfElsePractice;

public class CareerOption {
    public static void main(String[] args) {

        float f = 75.5f;

        if (f>65){
            System.out.println("You can get admission in Commerce branch");
        } else if (f>75 &&  f<85) {
            System.out.println("You can get admission in Pharmacy");

        } else if (f>85 && f>90) {
            System.out.println("You can choose career in Engineering");

        } else if (f>90) {
            System.out.println("You cam choose career in Medical Sector");

        }else {
            System.out.println("Art is always open for you");
        }
    }
}
