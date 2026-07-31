package com.bank;

public class DuplicateAccountException extends RuntimeException 
{
    public DuplicateAccountException(String message) 
    {
        super(message);
    }
}
