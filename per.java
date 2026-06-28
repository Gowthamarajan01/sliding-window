public class per{
    public static void main(String[]args){
        int[] arr = {1,2,3};
        int i =arr.length-2;
        while(i>=0 && arr[i] >= arr[i+1]){
            i--;
        }
        if(i>=0){
     int j = arr.length-1;
     while(arr[j] <= arr[i]){
        j--;
     }
     int temp = arr[i];
     arr[i] = arr[j];
     arr[j] = temp;
        }
       int l = i+1;
       int r  = arr.length-1;
       int temp = arr[l];
       arr[l] = arr[r];
       arr[r] = temp; 
       l++;
       i--;
      System.out.println(arr[i]+" ");
    }
}