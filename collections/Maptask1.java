package collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
public class Maptask1 {
    public static void main(String[] args) {
        Map<String,Integer> people = new HashMap<String,Integer>();
        people.put("Ali", 18);
        people.put("Vali", 25);
        people.put("Tom", 30);
        people.put("David", 21);

        for(Map.Entry<String,Integer> entry : people.entrySet()){
            System.out.println( entry.getKey()+ " "+ entry.getValue());
        }

        Iterator<Map.Entry<String,Integer>> it = people.entrySet().iterator();
        while(it.hasNext())
        {
            Map.Entry<String,Integer> entry = it.next();
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        System.out.println(people.toString());

        people.entrySet()
        .stream()
        .sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
        .forEach(entry -> System.out.println(entry.getKey()+ " " + entry.getValue()));

        Map<String, Integer> hashmap = new HashMap<>(people);
        System.out.println(hashmap);

        Map<String, Integer> treemap = new TreeMap<>(people);
        System.out.println(treemap);

        Map<String, Integer> descendingtreemap = new TreeMap<>(Comparator.reverseOrder());
        descendingtreemap.putAll(treemap);
        System.out.println(descendingtreemap);

        Map<String, Integer> linkedhmap = new LinkedHashMap<>(people);
        System.out.println(linkedhmap);



        
    }
}
