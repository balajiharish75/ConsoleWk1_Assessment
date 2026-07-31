package com.bank;

import org.mindrot.jbcrypt.BCrypt;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Bank 
{
    private final List<Account> accounts = new ArrayList<>();
    public Account createAccount(int id, String pin) 
    {
        for (Account existing : accounts)
        {
            if (existing.getId() == id)
            {
                throw new DuplicateAccountException("Account " + id + " already exists");
            }
        }
        String pinHash = BCrypt.hashpw(pin, BCrypt.gensalt());
        Account account = new Account(id, pinHash);
        accounts.add(account);
        return account;
    }

    public void deposit(int id, BigDecimal amount) 
    {
        Account account = find(id);
        account.setBalance(account.getBalance().add(amount));
    }

    public void withdraw(int id, String pin, BigDecimal amount) 
    {
        Account account = find(id);
        verifyPin(account, pin);
        if (amount.compareTo(account.getBalance()) > 0) 
        {
            throw new InsufficientFundsException("Insufficient funds: balance "
                    + account.getBalance() + " is less than withdrawal " + amount);
        }
        account.setBalance(account.getBalance().subtract(amount));
    }

    public BigDecimal checkBalance(int id, String pin) 
    {
        Account account = find(id);
        verifyPin(account, pin);
        return account.getBalance();
    }

    private Account find(int id) 
    {
        for (Account account : accounts) 
        {
            if (account.getId() == id) 
            {
                return account;
            }
        }
        throw new AccountNotFoundException("No account with id " + id);
    }

    private void verifyPin(Account account, String pin) 
    {
        if (!BCrypt.checkpw(pin, account.getPinHash())) 
        {
            throw new InvalidPinException("Incorrect PIN");
        }
    }
}
