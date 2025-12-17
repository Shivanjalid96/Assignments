package IfElsePractice;

public class ProfitLoss {
    public static void main(String[] args) {

        int costPrice = 400;
        int sellingPrice = 500;

        if (costPrice>sellingPrice){
            System.out.println("Loss:" +(costPrice-sellingPrice));

        }else if (sellingPrice>costPrice){
            System.out.println("Profit :"+(sellingPrice-costPrice));

        }else {
            System.out.println("Neither Profit Nor Loss");
        }
    }
}
