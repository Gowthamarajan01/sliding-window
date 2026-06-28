import java.util.*;
public class list{
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        Scanner sc  = new Scanner(System.in);
        // List<String> list1 = new ArrayList<>();
        // list1.add("gowthamarajan");
        // list1.add("aravinth");   
        // System.out.println(list1);     
        // list.add(1);
        //  list.add(2);
        //   list.add(3);
        //    list.add(4);
        //     list.add(5);
        //     list.remove(3);
        //     list.removeAll(list);
        //     list.clear();
        //     list.retainAll(list);
        //     System.out.println(list.size());
        //     System.out.println(list.isEmpty());
        //     System.out.println(list.contains(3));
        //     list.containsAll(list);
        //     System.out.println(list);
        int  n = sc.nextInt();
        for(int i = 0 ; i < n ;i++){
            list.add(sc.nextInt());
        }
        System.out.println(list);
        list.set(0,4);
        System.err.println(list.get(3));
        System.err.println(list);

    }
}