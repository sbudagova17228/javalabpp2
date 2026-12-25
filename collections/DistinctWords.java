package collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class DistinctWords {
    public static void main(String[] args) {
        String[] names = {"Charlie", "Khadija", "Aida", "Hasan", "Alice", "Sofiya", "Charlie"};
        Set<String> hashSet = new HashSet<>(Arrays.asList(names));
        System.out.println(hashSet);
        Set<String> LinkedHSet = new LinkedHashSet<>(Arrays.asList(names));
        System.out.println(LinkedHSet);
        Set<String> treeset = new TreeSet<>(Arrays.asList(names));
        System.out.println(treeset);
    }
}
