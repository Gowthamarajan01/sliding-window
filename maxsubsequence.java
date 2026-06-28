import java.util.*;
public class maxsubsequence{
    public static void main(String[] args) {
        int[] arr = {1,2,4,6,8,3,10};
        int count = 1; 
        int max = 1;
        Arrays.sort(arr);
        for(int i = 0;i<arr.length-1;i++){
                 if(arr[i]+1 == arr[i+1]){
                    count++;
                 }
                 else if(arr[i]==arr[i+1]){
                    continue;
                 }
                 else{
                    count = 1;
                 }
                 if(max  < count){
                    max = count ;
                 }
        }
        System.out.println(max);
    }
}