import java.util.*;
public class settype{
    public static void main(String[] args) {
        Set<Integer> set1 = new HashSet<>(Arrays.asList(10,20,30,40,50));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(11,20,30,4022,33,44));
    //     set1.addAll(set2);
    //  System.out.print(set1);
    //  set1.retainAll(set2);
    //      System.out.println(set1);
         set1.removeAll(set2);
         System.err.println(set1);
     }
} 