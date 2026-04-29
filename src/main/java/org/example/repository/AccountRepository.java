package org.example.repository;

import org.example.model.Account;
import org.example.model.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Repository
public class AccountRepository {
    private HashMap<String, List<Account>> accounts;
    public AccountRepository() {
        accounts = new HashMap<>();
    }
    public HashMap<String, List<Account>> getAccounts() {
        return accounts;
    }
    public Account getAccount(String id) {
        return accounts.get(id).stream().filter(accounts-> Objects.equals(accounts.getUuid(), id)).findFirst().orElse(null);
    }
    public void setAccount(Account account) {

    }
    public void deleteAccount(String id) {
        accounts.remove(id);
    }
    public void setAccounts(HashMap<String, Account> accounts) {}

}
