package JavaPractice;

public class Maximum {
    public static void main(String[] args) {

        int x= 29;
        int y = 9;

        if (x>y){
            System.out.println(x + "is maximum between" +x +"," + y);

        }else if (x==y){
            System.out.println(x +"&" + y+ "are equal");
        }else{
            System.out.println(y + "is maximum between" + y+ "," +x);
        }
    }
}
