package collections;
import java.util.Optional;
import java.util.Scanner;
import java.util.StringTokenizer;

public class OptionalDemo {

    public static Optional<String> findWord(String text, String prefix) {

        StringTokenizer st = new StringTokenizer(text);

        while (st.hasMoreTokens()) {

            String word = st.nextToken();

            if (word.toLowerCase().startsWith(prefix.toLowerCase())) {
                return Optional.of(word);
            }
        }

        return Optional.empty();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = sc.nextLine();

        System.out.println("Enter prefix:");
        String prefix = sc.nextLine();

        Optional<String> result = findWord(text, prefix);

        if (result.isPresent()) {
            System.out.println("Found: " + result.get());
        } else {
            System.out.println("No word found.");
        }
    }
}
