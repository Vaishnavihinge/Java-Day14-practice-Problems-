import java.util.ArrayList;
import java.util.List;

public class SortStringListUsingLambda {
    public static void main(String [] args){
       List<String> list = new ArrayList<>() ;
       list.add("ABC");
       list.add("DEF");
       list.add("GHI");
       list.add("MNO");
       list.add("JKL");

       list.sort((s1, s2) -> s1.compareTo(s2));
       System.out.println("Sorted List : " + list);
    }
}
