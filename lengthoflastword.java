import java.util.*;
public class lengthoflastword{
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        String s = sc.nextLine();
         String [] arr = s.trim().split(" ");
         System.out.println(arr[arr.length-1].length());
    }
}