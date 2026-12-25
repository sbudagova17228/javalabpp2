package collections;

public class Account implements Comparable<Account>{
    private String firstname;
    private String lasttname;
    private double balance;

    public Account(String firstname, String lastname, double balance){
        this.firstname=firstname;
        this.lasttname=lastname;
        this.balance=balance;
    }

    public double getbalance(){
        return balance;
    }
    @Override
    public int compareTo(Account other){
        String thisfullname = this.firstname + " "+ this.lasttname;
        String otherfullname = other.firstname + " "+ other.lasttname;
        return thisfullname.compareTo(otherfullname);

    }

    @Override
    public String toString(){
        return "[ Name: " + this.firstname+ " "+ this.lasttname + " Balance: "+ this.balance + " ]";
    }

}
