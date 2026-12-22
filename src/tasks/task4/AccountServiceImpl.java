package tasks.task4;

import java.util.ArrayList;
import java.util.List;

public class AccountServiceImpl implements AccountService{
    private List<Account> Accounts;
    private long idManager;

    public AccountServiceImpl() {
        idManager=0;
        Accounts= new ArrayList<Account>();
    }

    @Override
    public Account createAccount(User owner){
        Account ac = new Account(nextId(),0,owner);
        addAccount(ac);
        return ac;
    }

    private long nextId(){
        setIdManager(getIdManager()+1);
        return getIdManager();
    }

    public List<Account> getAccounts() {
        return Accounts;
    }

    public void addAccount(Account account) {
        Accounts.add(account);
    }

    public long getIdManager() {
        return idManager;
    }

    public void setIdManager(long idManager) {
        this.idManager = idManager;
    }

    @Override
    public Account findAccountByOwnerId(long id) {
        for( Account ac: getAccounts()){
            if(id == ac.getOwner().getId()){
                return ac;
            }
        }
        return null;
    }

    @Override
    public long countAccountsWithBalanceGreaterThan(long value) {
        long nAccounts = 0;
        for(Account ac: getAccounts()){
            if(ac.getBalance() > value)nAccounts+=1;
        }
        return nAccounts;
    }
}
