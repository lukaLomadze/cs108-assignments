import java.util.HashSet;
import java.util.Set;

public class AccountManager {
    Set<Account> accounts;
    AccountManager() {
        accounts = new HashSet<>();
       addAccount("Patrick", "1234");
       addAccount("Molly", "FloPup");
    }

    public boolean accountExists(String username) {
        if(username == null) return false;
        for(Account account : accounts) {
            if(account.getName().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;

    }
    public Account getAccount(String username, String password) {
        for(Account account : accounts) {
            if(account.getName().equalsIgnoreCase(username) && account.getPassword().equals(password)) {
                return account;
            }
        }
        return null;
    }


    public boolean addAccount(String username, String password) {
        if(accountExists(username)) {
            return false;
        }
        accounts.add(new Account(username, password));
        return true;
    }

}
