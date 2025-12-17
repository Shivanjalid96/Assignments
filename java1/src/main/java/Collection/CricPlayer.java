package Collection;

import java.util.*;

 class SortDemo implements Comparable<SortDemo>{

    int jerNo;
    String pName;
    float avg;

    SortDemo(int jerNo,String pName,float avg){

        this.jerNo = jerNo;
        this.pName = pName;
        this.avg = avg;
    }
   public int compareTo(SortDemo obj){

       // return (int)(avg-obj.avg);    //[KLRahul, Rohit, Virat]  // MSDhoni delete bcoz same avg
        return (pName.compareTo(obj.pName));      // sort data by String
       // return  jerNo - obj.jerNo;
    }
    public String toString(){
        return pName;
    }
}
class CricPlayer{

    public static void main(String[] args) {

        TreeSet ts = new TreeSet();

        ts.add(new SortDemo(18,"Virat",55.33f));  //same avg as MSDhoni
        ts.add(new SortDemo(45,"Rohit",51.20f));
        ts.add(new SortDemo(1,"KLRahul",30.5f));
        ts.add(new SortDemo(7,"MSDhoni",50.33f));  //same avg as MSDhoni

        System.out.println(ts);
    }
}
//[KLRahul, MSDhoni, Virat, Rohit]