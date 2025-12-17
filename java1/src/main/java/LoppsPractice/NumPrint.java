package LoppsPractice;

public class NumPrint {
    public static void main(String[] args) {

        int number = 301071;

        int numVal =0;
        int temp = number;

        while (temp!=0){

            numVal = numVal*10+(temp%10);

            temp/=10;

            System.out.println(temp);
            System.out.println(numVal);
            System.out.println(number);
        }
    }
}
//30107
//1
//301071
//3010
//17
//301071
//301
//170
//301071
//30
//1701
//301071
//3
//17010
//301071
//0
//170103
//301071