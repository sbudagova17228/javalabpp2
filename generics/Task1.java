package generics;
import java.awt.Point;


public class Task1 {
    
    public static void main(String[] args) {
        Integer[] intarr = {5, 2, 8, 1, 9};
        Double[] doublearr = {3.5, 2.1, 8.4, 1.2};
        String[] strarr = {"Ali", "Sadi", "Vali", "Leman"};

        Point[] ptarr = {
                new Point(2, 3),
                new Point(4, 5),
                new Point(1, 8)
        };

        printElements(intarr);
        printElements(doublearr);
        printElements(strarr);
        printElements(ptarr);

    }

    public static <T> void printElements(T[] arr) {

        for (T item : arr) {
            System.out.println(item);
        }
    }
}
