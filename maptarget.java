import java.util.*;
public class maptarget{
public static void main(String[]args){
    Map<Integer,Integer> map= new HashMap<>();
             int[] arr = {2,11,7,15};
             int target = 9;
             for(int i =0 ;i < arr.length;i++){
               int d = target - arr[i];
               if(map.containsKey((d))){
                System.out.println(map.get(d)+" "+i);
                return;
               }
               map.put(arr[i],i);
                      }
             }
}

             
