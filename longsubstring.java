import java.util.*;
public class longsubstring{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
         HashSet<Character> set = new HashSet<>();
        int left = 0;
        int max =0;
         for(int i= 0; i < s.length();i++){
                while(set.contains(s.charAt(i))){
                    set.remove(s.charAt(i));
                    left++;
                }
                set.add(s.charAt(i));
                max=Math.max(max,i-left+1);
         }
         System.out.println(max);
    }
}