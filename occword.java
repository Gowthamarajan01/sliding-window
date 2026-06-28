import java.util.*;
public class occword{
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    String s  = sc.nextLine();
    String[] word = s.split(" ");
    HashMap <String, Integer> map = new HashMap<>();
       for(String words : word){
        map.put(words,map.getOrDefault(words,0)+1);
      
       }
       for(Map.Entry<String,Integer> entry : map.entrySet()){
        System.out.println("frequeny of " +entry.getKey()+ " is : " +entry.getValue());
       }
       }
       }
  
