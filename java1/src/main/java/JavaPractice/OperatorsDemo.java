package JavaPractice;

public class OperatorsDemo {
    public static void main(String[] args) {

        int num_1 = 44;
        int num_2 =88;

        num_1+= num_2;
        num_2+=6;

        System.out.println(num_1);
        System.out.println(num_2);

        num_1= 25;
        num_2*=2;

        num_1 = num_2;
        System.out.println(num_1);

        num_2%= num_1;
        System.out.println(num_2);
    }
}
// 132
//94
//188
//0