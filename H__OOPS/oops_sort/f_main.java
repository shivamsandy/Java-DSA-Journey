public class f_main {
    public static void main(String[] args) {
        x_BankAccount account = new x_BankAccount("1234", 5000,"sandy");

         System.out.println("Account Holder: " + account.getAccountHolder());
         
        account.deposit(1000);
        account.withdraw(200);     // Correct PIN - works
        
    }
    
}
