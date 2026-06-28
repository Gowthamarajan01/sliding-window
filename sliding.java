public class sliding{
    public static void  main(String[] args){
        int [] arr = {5,2,-1,0,3,6};
        int k = 3;
        int n = arr.length;
        int maxSum = -1;
        int curSum = 0;
        for(int i = 0; i < k; i++){
          curSum+=arr[i];
        }
          maxSum = curSum;
           for(int j = k; j < n;j++){
             curSum = curSum - arr[j-k] + arr[j];
             maxSum = Math.max(curSum , maxSum);
        
           }
        
         System.out.println(maxSum);
        }
    }
