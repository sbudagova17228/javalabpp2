package collections;
import java.util.Comparator;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class CharOccurences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        Map<Character,Integer> charmap= new TreeMap<>();
        for(int i =0; i<input.length(); i++){
            char ch= input.charAt(i);
            charmap.put(ch, i);
        }
        System.out.println(charmap);
        Map<Character,Integer> descendingcharmap= new TreeMap<>(Comparator.reverseOrder());
        descendingcharmap.putAll(charmap);
        System.out.println(descendingcharmap);
    }
}
