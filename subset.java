import java.util.*;
public class subset{
    public static void main(String args[]){
Set<Integer> set1 = new HashSet<>(Arrays.asList(2,4,6,7,8));
Set<Integer> set2 = new HashSet<>(Arrays.asList(4,7,6));

if(set1.containsAll(set2)){
    System.err.println("subset");
}
else{
    System.err.println("not subset");
}

}
}