import java.util.*;
public class maxprod{
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
         int[] arr = new int[n]; 
         for(int i = 0; i < n ;i++){
            arr[i] = sc.nextInt();
         }
         for(int i = 0;i < arr.length;i++){
            System.out.print(arr[i]+" ");
         }
         int  max  = arr[0];
         int min= arr[0];
         int result  = arr[0];
         for(int  i = 0 ; i < arr.length; i++){
                if(arr[i] < 0){
                    int temp = max;
                    max = min;
                    min = temp;
                }
                max = Math.max(arr[i] , max*arr[i]);
                min = Math.max(arr[i] , min*arr[i]);
                result = Math.max(result , max);
         }
         System.err.println(result);
    }
}