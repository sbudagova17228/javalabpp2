package collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class CatchingResults 
{

    public static String leastMost(String input){
        Map<Character,Integer> charmap= new HashMap<>();
        for(int i=0; i<input.length(); i++){
            char ch = input.charAt(i);
            charmap.put(ch, charmap.getOrDefault(ch, 0)+1);
        }
        int max =Integer.MIN_VALUE;
        int min= Integer.MAX_VALUE;
        char most = ' ';
        char least = ' ';
        for(Map.Entry<Character,Integer> entry : charmap.entrySet()){
            if(entry.getValue()>max){
                max = entry.getValue();
                most = entry.getKey();
            }
            if(entry.getValue()<min){
                min = entry.getValue();
                least = entry.getKey();
            }

        }
        return most + ": "+ max +" , "+ least+ " : "+min;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String userinput = sc.next();
        System.out.println(leastMost(userinput));
    }
    
}
