package com.bank;

import java.math.BigDecimal;

public class Account 
{
    private final int id;
    private final String pinHash;
    private BigDecimal balance;

    public Account(int id, String pinHash) 
    {
        this.id = id;
        this.pinHash = pinHash;
        this.balance = BigDecimal.ZERO;
    }

    public int getId() 
    {
        return id;
    }

    public String getPinHash() 
    {
        return pinHash;
    }

    public BigDecimal getBalance() 
    {
        return balance;
    }

    public void setBalance(BigDecimal balance) 
    {
        this.balance = balance;
    }

    @Override
    public String toString() 
    {
        return "Account{id=" + id + ", pinHash=" + pinHash + ", balance=" + balance + '}';
    }
}
