package tasks.task4;

public class Account{

    private final long id;
    private long balance;
    private final User owner;

    public Account(long id, long balance, User owner) {
        this.id = id;
        this.balance = balance;
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", balance=" + balance +
                ", owner=" + owner +
                '}';
    }

    public long getId() {
        return id;
    }

    public long getBalance() {
        return balance;
    }

    private void setBalance(long bal){
        balance = bal;
    }

    public void deposit(long money){
        setBalance(getBalance()+money);
    }

    public User getOwner() {
        return owner;
    }
}