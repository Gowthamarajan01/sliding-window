import java.util.*;
public class duplicate{
 public static void main(String[] args) {
     Set<Integer> duplicate = new HashSet<>();
     int[] arr = {2,3,3,3,4,4,5,5,6,6,7,8,9};
     for(int i : arr){
        duplicate.add(i);

        }
        System.err.println(duplicate);
 }
}
