import java.util.*;
public class mapdup{
    public static void main(String[] args) {
        Map<Character,Integer> map = new LinkedHashMap<>();
        String s = "Gowthamarajan";
        char[]ch = s.toCharArray();
        for(char c : ch){
              map.put(c,map.getOrDefault(c,0)+1) ;
        }
              for(char c1 :s.toCharArray())
             if(map.get(c1)==1){
               System.out.print(c1);
              
              }
        
              }
        } 
      
    
