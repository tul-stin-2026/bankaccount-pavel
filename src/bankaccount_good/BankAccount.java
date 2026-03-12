package bankaccount_good;

public class BankAccount { // Definice třídy.

    private double balance; // Stav účtu je private, nejde k němu přistupovat přímo zvenku, což je základ zapouzdření.

    public BankAccount(double initialBalance) { // Konstruktor pro vytvoření objektu.
        if (initialBalance >= 0) { // Validace vstupu – nejde zadat záporný počáteční stav.
            this.balance = initialBalance;
        } else {
            this.balance = 0;
        }
    }

    public double getBalance() { // Getter – bezpečné čtení hodnoty.
        return balance;
    }

    public void deposit(double amount) { // Peníze jde přidat jen pokud jsou kladné.
        if (amount > 0) {
            balance += amount;
        } /*else {
            throw new IllegalArgumentException("Snaha o přidání záporné částky!");
        }*/
    }

    public void withdraw(double amount) { // Nejde vybrat víc než je na účtu.
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

/*
Objekt si hlídá svůj stav sám, což je hlavní smysl zapouzdření.
*/