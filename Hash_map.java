
import java.util.*;

public class Hash_map {
    public static void main(String[] args) {
        HashMap<String,Integer> map=new HashMap<>();
        //insertion operation in hash map
        map.put("India", 120);
        map.put("Us", 30);
        map.put("China", 150);

        // System.out.println(map);
        //Search

        // if(map.containsKey("China")){
        //     System.out.println(true);
        // }
        // else{
        //     System.out.println(false);
        // }

        // System.out.println(map.get("China"));
        // System.out.println(map.get("Indonesia"));

        // for (Map.Entry<String, Integer> e : map.entrySet()) {
        //     System.out.println(e.getKey());
        //     System.out.println(e.getValue());
        // }

        Set<String> keys=map.keySet();
        for(String key:keys){
            System.out.println(key+" "+map.get(key));
        }
    }
}
