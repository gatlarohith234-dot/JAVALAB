public class BankAccountTest {

 

   public static void main(String[] args) {

 

       // Test Case 1: Create account

       BankAccount account = new BankAccount("rohith", 5000);

 

       System.out.println("Initial Balance: " + account.getBalance());

 

       // Test Case 2: Valid deposit

       account.deposit(2000);

       System.out.println("After Deposit: " + account.getBalance());

 

       // Test Case 3: Valid withdrawal

       account.withdraw(1000);

       System.out.println("After Withdrawal: " + account.getBalance());

 

       // Test Case 4: Invalid withdrawal

       account.withdraw(10000);

       System.out.println("After Invalid Withdrawal: " + account.getBalance());

 

       // Test Case 5: Invalid deposit

       account.deposit(-500);

       System.out.println("After Invalid Deposit: " + account.getBalance());

 

       // Test Case 6: Negative initial balance

       BankAccount account2 = new BankAccount("sridhar", -1000);

       System.out.println("Second Account Balance: " + account2.getBalance());

 

       // Test Case 7: Try direct access

       // account.balance = -500;

       // This produces a compilation error because balance is private.

 

   }

}
