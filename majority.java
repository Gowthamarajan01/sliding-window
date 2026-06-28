public class majority{
    public static void main(String[] args) {
        int[] arr ={1,2,3,3,3};
        int count = 1;
        int max = 0;
        int result = -1;
           int n = arr.length;
           for(int   i = 0; i < n ;i++){
            for(int  j = i+1;j < n;j++){
                if(arr[i]==arr[j]){
                    count++;
                }
            }
            if(count  > max ){
                max = count;
              result = arr[i];
            }
           }
           if(max > 1  ){
            System.out.println(result);
           }
           else{
            System.err.println(-1);
           }
    }
}