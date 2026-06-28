import java.util.*;
public class target{
    public static void main(String[]args){
         int[] arr = {2000,500,1000,500,3000,500,500};
         int target = 500;
         for(int i =arr.length-1;i>=0;i--){
            if(arr[i]==target){
                System.out.println(i);
                break;
            }
         }
    }
}