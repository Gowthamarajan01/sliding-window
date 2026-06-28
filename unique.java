import java.util.*;
public class unique{
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        String s = "java is easy and java is powerful";
        String[] s1 = s.split(" ");
        for(String s2 : s1 ){
            set.add(s2);
        }
        System.out.println(set.size());
    }
}