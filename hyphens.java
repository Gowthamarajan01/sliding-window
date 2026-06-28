
import java.util.Scanner;

public class hyphens{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        StringBuilder sa = new StringBuilder();
           StringBuilder sb = new StringBuilder();
           for(char ch : s.toCharArray()){
            if(ch=='-'){
                sa.append(ch);
            }
            else{
                sb.append(ch);
            }
           }
           String result = sa.toString() +sb.toString();
           System.err.println(result);
           
    }
    }
    