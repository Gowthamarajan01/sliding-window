import java.util.*;
public class occurance{
    public static void main(String[]args){
      /*  Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        char ch = sc.next().charAt(0);
        int count = 0;
        for(char c : s1.toCharArray()){
            if(c==ch){
                count++;
            }
        }
        System.out.println(count);*/
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        for(char ch ='a';ch<='z';ch++){
            int count=0;
            for(int i=0;i<s1.length();i++){
               if(s1.charAt(i)==ch){
                count++;
               }
            }
            if(count>0  ){
                System.out.println(ch+"-"+count);
            }
        }
    }
}