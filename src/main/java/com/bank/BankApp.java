package com.bank;
import java.math.BigDecimal;
import java.util.Scanner;

public class BankApp 
{
    private final Bank bank = new Bank();
    private final Scanner scanner = new Scanner(System.in);

    public void run() 
    {
        while (true) 
        {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Create account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check balance");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();
            switch (choice) 
            {
                case "1" -> createAccount();
                case "2" -> deposit();
                case "3" -> withdraw();
                case "4" -> checkBalance();
                case "5" -> {
                    System.out.println("Goodbye.");
                    return;
            }
                default -> System.out.println("Invalid choice.");
         }
    }
}

    private void createAccount() 
    {
        int id = readId();
        System.out.print("PIN: ");
        String pin = scanner.nextLine();
        try 
            {
                bank.createAccount(id, pin);
                System.out.println("Account " + id + " created.");
            } 
        catch (DuplicateAccountException e) 
            {
                System.out.println(e.getMessage());
            }
    }

    private void deposit() 
    {
        int id = readId();
        System.out.print("Amount: ");
        BigDecimal amount = readAmount();
        try 
            {
                bank.deposit(id, amount);
                System.out.println("Deposited " + amount + " into account " + id + ".");
        }     
        catch (AccountNotFoundException e) 
            {
                System.out.println(e.getMessage());
            }
    }

    private void withdraw() 
    {
        int id = readId();
        System.out.print("PIN: ");
        String pin = scanner.nextLine();
        System.out.print("Amount: ");
        BigDecimal amount = readAmount();
        try 
        {
            bank.withdraw(id, pin, amount);
            System.out.println("Withdrew " + amount + " from account " + id + ".");
        } 
        catch (AccountNotFoundException | InvalidPinException | InsufficientFundsException e) 
        {
            System.out.println(e.getMessage());
        }
    }

    private void checkBalance() 
    {
        int id = readId();
        System.out.print("PIN: ");
        String pin = scanner.nextLine();
        try 
        {
            System.out.println("Balance: " + bank.checkBalance(id, pin));
        } 
        catch (AccountNotFoundException | InvalidPinException e)
        {
            System.out.println(e.getMessage());
        }
    }

    private int readId()
    {
        System.out.print("Account id: ");
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private BigDecimal readAmount() 
    {
        return new BigDecimal(scanner.nextLine().trim());
    }

    public static void main(String[] args) 
    {
        new BankApp().run();
    }
}
