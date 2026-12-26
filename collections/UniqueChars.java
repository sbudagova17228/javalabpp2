package collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class UniqueChars {
    public static List<Character> distinctChars(String input){
        List<Character> characters= new ArrayList<>();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            characters.add(ch);
        }
       return characters.stream().distinct().toList();

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        System.out.println(distinctChars(input));
    }
}
