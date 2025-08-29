package Implementation;

import Model.Account;
import Model.EWallet;

public class AccountServiceImpl implements AccountService {
    private EWallet eWallet = new EWallet();

     protected Account findByUserName(String userName) {
        return eWallet.getAccounts().stream()
                .filter(acc -> acc.getUserName().equals(userName))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean createAccount(Account account) {
        if (findByUserName(account.getUserName()) != null) {
            return false; // already exists
        }
        eWallet.getAccounts().add(account);
        return true;
    }

    @Override
    public Account getAccount(Account account) {
        Account found = findByUserName(account.getUserName());
        if (found != null && found.getPassword().equals(account.getPassword())) {
            return found;
        }
        return null;
    }

    @Override
    public boolean deposit(Account account, double amount) {
        Account found = findByUserName(account.getUserName());
        if (found != null) {
            found.setBalance(found.getBalance() + amount);
            return true;
        }
        return false;
    }

    @Override
    public boolean withdraw(Account account, double amount) {
        Account found = findByUserName(account.getUserName());
        if (found != null && amount <= found.getBalance()) {
            found.setBalance(found.getBalance() - amount);
            return true;
        }
        return false;
    }

    @Override
    public boolean transfer(Account sender, Account receiver, double amount) {
        Account from = findByUserName(sender.getUserName());
        Account to = findByUserName(receiver.getUserName());
        if (from != null && to != null && from.getBalance() >= amount) {
            from.setBalance(from.getBalance() - amount);
            to.setBalance(to.getBalance() + amount);
            return true;
        }
        return false;
    }


    public boolean removeAccount(Account account) {
        Account found = findByUserName(account.getUserName());
        if (found != null) {
            return eWallet.getAccounts().remove(found);
        }
        return false;
    }
}
