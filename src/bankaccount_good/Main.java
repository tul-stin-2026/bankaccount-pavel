package bankaccount_good;

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);
        account.deposit(500); // + 500
        account.deposit(-500); // + 500
        account.withdraw(500); // - 500
        account.withdraw(1500); // neproběhne
        System.out.println(account.getBalance());
    }
}