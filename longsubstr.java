import java.util.*;

public class longsubstr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                String sub = s.substring(i, j);
                String rev = new StringBuilder(sub).reverse().toString();

                if (sub.equals(rev)) {
                    list.add(sub);
                }
                  
            }
             
        }

        int max = 0;
        for (String str : list) {
            if (str.length() > max) {
                max = str.length();
            }
        }
        
        System.out.println(max);
    }
}