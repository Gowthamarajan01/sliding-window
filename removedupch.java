import java.util.*;
public class removedupch{
    public static void main(String[] args) {
        Map<Character,Integer> map = new LinkedHashMap<>();
        String s = "Gowthamarajan";
        char[]ch = s.toCharArray();
        for(char c : ch){
              map.put(c,1) ;
        }
            //   for(char c1 :s.toCharArray())
            //  if(map.get(c1)==1){
            //    System.out.print(c1);
              
            //   }
            for(char m : map.keySet()){
        System.out.print(m);
              }
        } 
}
      
    
