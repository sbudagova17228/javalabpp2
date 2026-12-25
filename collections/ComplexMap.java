package collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
public class ComplexMap {
    Map<String, ArrayList<String>> friendsMap = new HashMap<>();
    public static void main(String[] args) {
    
        ComplexMap cm = new ComplexMap();

        cm.addFriends("Ali", "Vali");
        cm.addFriends("Ali", "Sadi");
        cm.addFriends("Vali", "Sadi");

        System.out.println(cm.friendsMap); 

    }

public void addFriends(String f1, String f2){
        if(!f1.equals(f2))
        {
            if(!friendsMap.containsKey(f1)){
                friendsMap.put(f1, new ArrayList<>());
            }
            if(!friendsMap.containsKey(f2)){
                friendsMap.put(f2, new ArrayList<>());
            }
            if(!friendsMap.get(f1).contains(f2)){
                friendsMap.get(f1).add(f2);
            }
            if(!friendsMap.get(f2).contains(f1)){
                friendsMap.get(f2).add(f1);
            }
        }
    }
     public void removeFriends(String f1, String f2) {

        if (friendsMap.containsKey(f1)) {
            friendsMap.get(f1).remove(f2);
        }

        if (friendsMap.containsKey(f2)) {
            friendsMap.get(f2).remove(f1);
        }
    }
}