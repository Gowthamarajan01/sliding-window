import java.util.*;
public class duplicateremove {
    public static void main(String[] Args){
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        ArrayList<Character> duplicate = new ArrayList<>();
          StringBuilder result = new StringBuilder();
          //char[] ch = s1.toCharArray();
          for(char ch : s1.toCharArray() ){
            if(!duplicate.contains(ch)){
                duplicate.add(ch);
                result.append(ch);
            }
          }
          System.out.println(result);
    }
}
 