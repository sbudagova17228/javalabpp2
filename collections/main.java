package collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class main {
    public static void main(String[] args) {
        List<Account> accounts = new ArrayList<>();
        accounts.add(new Account("Aida", "Ildirimzade", 600));
        accounts.add(new Account("Sofiya", "Budagova", 100));
        accounts.add(new Account("Khadija", "thebatman", 150));
        System.out.println("Original: " + accounts);

        List<Account> byName = new ArrayList<>(accounts);
        Collections.sort(byName);
        System.out.println("By fullname: " + byName);

        List<Account> byBalance = new ArrayList<>(accounts);
        Collections.sort(byBalance, new AccountBalanceComparator());
        System.out.println("By balance: " + byBalance);

    }
}
