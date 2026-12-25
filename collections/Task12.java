package collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Task12 {
    public static void main(String[] args) {
        List<Integer> intlist = new ArrayList<>();
        intlist.add(5);
        intlist.add(10);
        intlist.add(11);
        intlist.add(7);
        intlist.add(2);
        System.out.println(intlist.toString());

        for(int i =0; i<intlist.size(); i++){
            System.out.print(intlist.get(i)+ " ");
        }

        for(Integer num : intlist){
            System.out.print(num + " ");
        }

        Iterator<Integer> it= intlist.iterator();
        while(it.hasNext()){
            System.out.println(it.next() + " ");
        }


        List<String> shoppinglist = new ArrayList<>();
        shoppinglist.add("coffee");
        shoppinglist.add("tea");
        shoppinglist.add("bread");
        shoppinglist.add("butter");
        shoppinglist.add("eggs");

        Iterator<String> it2 = shoppinglist.iterator();
        while(it2.hasNext()){
            System.out.println(it2.next()+ " ");
        }
        shoppinglist.remove("bread");
        System.out.println(shoppinglist);
        shoppinglist.remove(2);
        System.out.println(shoppinglist);

        List<String> new_shoppinglist = new ArrayList<>();
        new_shoppinglist.addAll(shoppinglist);
        new_shoppinglist.add("apple");
        new_shoppinglist.add("kiwi");
        System.out.println(new_shoppinglist);
        if(new_shoppinglist.contains("tea")){
            System.out.println("Tea is in the shoppint list");
        }

        LinkedList<String> newnew = new LinkedList<>();
        newnew.add("tomato");
        newnew.add("potato");
        newnew.addAll(new_shoppinglist);
        System.out.println(newnew);
        newnew.remove(0);
        System.out.println(newnew);
        newnew.remove(newnew.size()-1);
        System.out.println(newnew);

        Collections.sort(intlist);
        System.out.println(intlist);

        new_shoppinglist.sort(null);
        System.out.println(new_shoppinglist);

        Comparator<String> comparator= new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return Integer.compare(a.length(), b.length());
            }
        };
        newnew.sort(comparator);
        System.out.println(newnew);

        newnew.sort(new ReverseStringComparator());
        System.out.println(newnew);

    }
}
