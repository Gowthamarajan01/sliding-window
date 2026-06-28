import java.util.*;
public class map{
    public static void main(String[]args){
        Map<String , Integer> map = new LinkedHashMap<>(Map.of("Gowtham-->",12345678,"abi-->",87654321,"tharaneesh-->",87654321,"deva-->",87654321,"suriya-->",87654321));
        // map.put("Gowtham-->",12345678);
        // map.put("abi-->",87654321);
        //   map.put("tharaneesh-->",87654321);
        //    map.put("deva-->",87654321);
        //     map.put("suriya-->",87654321);
            System.err.println(map);
            System.out.println(map.get("Gowtham-->")+" ");
    }
}