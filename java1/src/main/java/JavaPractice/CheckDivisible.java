package JavaPractice;

public class CheckDivisible {
    public static void main(String[] args) {

        int num = 21;

        if(num %3 ==0 && num%7 ==0){
            System.out.println(num + ": is divisible by 3 & 7");

        }else if (num%3==0){
            System.out.println(num + ": is divisible by 3");

        }else if (num%7 ==0){
            System.out.println(num + " : is divisible by 7");

        }else{
            System.out.println(num + ": is neither divisible by 3 nor by 7");
        }
    }
}

//21: is divisible by 3 & 7