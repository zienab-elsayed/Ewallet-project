package Implementation;

import Model.Account;

public interface AccountService {
    boolean createAccount(Account account);
    Account getAccount(Account account);
    boolean deposit(Account account, double amount);
    boolean withdraw(Account account, double amount);
    boolean transfer(Account account,  Account resiver, double amount);
}
