public class BankAccount {

 

   // Private fields

   private String accountHolder;

   private double balance;

 

   // Constructor

   public BankAccount(String accountHolder, double balance) {

 

       this.accountHolder = accountHolder;

 

       if (balance >= 0) {

           this.balance = balance;

       } else {

           this.balance = 0;

       }

   }

 

   // Getter for account holder

   public String getAccountHolder() {

       return accountHolder;

   }

 

   // Getter for balance

   public double getBalance() {

       return balance;

   }

 

   // Setter for account holder

   public void setAccountHolder(String accountHolder) {

       this.accountHolder = accountHolder;

   }

 

   // Deposit method

   public void deposit(double amount) {

       if (amount > 0) {

           balance += amount;

       } else {

           System.out.println("Invalid deposit amount");

       }

   }

 

   // Withdraw method

   public void withdraw(double amount) {

       if (amount > 0 && amount <= balance) {

           balance -= amount;

       } else {

           System.out.println("Invalid withdrawal");

       }

   }

}