package ForLoopPractice;

public class ProductOfNaturalNoWhileLoop {
    public static void main(String[] args) {

        int product = 1;
        int  start = 1;
        int  end = 10;

        while(start <= end){

            product =product * start;
            start++;
        }
        System.out.println("Product : " + product);  //Product :3628800
    }
}
