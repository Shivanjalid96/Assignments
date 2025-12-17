package IfElsePractice;

public class RealTimeIfElse {
    public static void main(String[] args) {

        int price = 4000;

        if (price>500 && price<=1000){
            System.out.println("Get 3% off ");

        }else if (price>1000 && price<=3000){
            System.out.println("Get 5% off");

        } else if (price>3000 && price<=4000) {
            System.out.println("Get 10% off");

        }else if (price>4000 && price<=8000){
            System.out.println("Get 20% off");

        } else if (price>8000) {
            System.out.println("Get 40% extra off");

        }else {
            System.out.println("No Discount");
        }
    }
}
