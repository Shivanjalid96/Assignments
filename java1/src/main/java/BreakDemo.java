public class BreakDemo {

    public static void main(String[] args) {

        for (int i = 1; i <= 50; i++) {

            if (i % 4 == 0 && i % 5 == 0) {   // both 4 & 5 divide 20  and condition is true output till 19
                break;
            }
            System.out.println(i);
        }

            for (int j = 1; j <= 100; j++) {
                if (j % 4 == 0 && j % 5 == 0) {
                    System.out.println("Hello");
                } else {
                    System.out.println(j);
                }
            }
        }


    }
