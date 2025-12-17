package LoppsPractice;

public class SkipVowels {
    public static void main(String[] args) {

        for (char ch=65; ch<91; ++ch){

            if (ch=='A' || ch=='E' || ch=='I' | ch=='O' || ch=='U'){
                continue;
            }
            System.out.println(ch);
        }
    }
}
//B
//C
//D
//F
//G
//H
//J
//K
//L
//M
//N
//P
//Q
//R
//S
//T
//V
//W
//X
//Y
//Z