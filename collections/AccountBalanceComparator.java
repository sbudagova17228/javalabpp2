package collections;

import java.util.Comparator;

public class AccountBalanceComparator implements Comparator<Account>{
    @Override
    public int compare(Account a, Account b){
        return Double.compare(a.getbalance(), b.getbalance());
    }
}
