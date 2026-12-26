package collections;

import java.util.HashMap;
import java.util.Map;

public class Grades {

    public static void main(String[] args) {
        Map<String, Double> stgpa = new HashMap<>();
        stgpa.put("Xalil", 3.51);
        stgpa.put("Mered", 2.34);
        stgpa.put("Leman", 2.95);
        stgpa.put("Letafet", 3.04);
        stgpa.put("Ali", 4.00);
        System.out.println("Highest gpa: ----------");
       double max= stgpa.values().stream().mapToDouble(Double::doubleValue).max().orElse(0);
       stgpa.entrySet().stream().filter(x-> x.getValue()==max).forEach(x -> System.out.println(x.getKey()));
       double sum= stgpa.values().stream().mapToDouble(Double::doubleValue).sum();
       double avg = sum/stgpa.entrySet().stream().count();
       System.out.println("number of students Lower than avg gpa: ----------");
       long low= stgpa.entrySet().stream().filter(x -> x.getValue()<avg).count();
        System.out.println(low);
    }
    
}
