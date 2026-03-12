package bankaccount_good;

// Import anotace @BeforeEach, která označuje metodu spouštěnou před každým testem.
import org.junit.jupiter.api.BeforeEach;

// Import anotace @Test pro označení testovacích metod.
import org.junit.jupiter.api.Test;

// Import statických assert metod z JUnitu.
import static org.junit.jupiter.api.Assertions.*;

// Definice testovací třídy pro BankAccount.
class BankAccountAdvancedTest {

    // Proměnná sdílená mezi testy.
    // Každý test si do ní přes @BeforeEach dostane novou instanci účtu.
    private BankAccount account;

    // Tato metoda se spustí před každým jednotlivým testem.
    @BeforeEach
    void setUp() {

        // Vytvoření nového účtu s počátečním zůstatkem 100.
        // Díky tomu každý test začíná ze stejného stavu.
        account = new BankAccount(100);
    }

    // Test ověřuje, že konstruktor správně nastaví kladný počáteční zůstatek.
    @Test
    void constructorShouldSetPositiveInitialBalance() {

        // Vytvoření nového účtu s počátečním stavem 200.
        BankAccount account = new BankAccount(200);

        // Ověření, že getter vrátí přesně nastavenou hodnotu.
        assertEquals(200, account.getBalance());
    }

    // Test ověřuje, že nulový počáteční zůstatek je stále nula.
    @Test
    void constructorShouldSetZeroForZeroInitialBalance() {

        // Vytvoření účtu se záporným počátečním stavem.
        BankAccount account = new BankAccount(0);

        // Ověření, že se zůstatek nastaví na 0.
        assertEquals(0, account.getBalance());
    }

    // Test ověřuje, že záporný počáteční zůstatek je nahrazen nulou.
    @Test
    void constructorShouldSetZeroForNegativeInitialBalance() {

        // Vytvoření účtu se záporným počátečním stavem.
        BankAccount account = new BankAccount(-50);

        // Ověření, že se zůstatek nastaví na 0.
        assertEquals(0, account.getBalance());
    }

    // Test ověřuje, že getBalance vrací aktuální stav účtu.
    @Test
    void getBalanceShouldReturnCurrentBalance() {

        // Ověření, že účet vytvořený v setUp má zůstatek 100.
        assertEquals(100, account.getBalance());
    }

    // Test ověřuje, že deposit přičte kladnou částku k zůstatku.
    @Test
    void depositShouldIncreaseBalanceForPositiveAmount() {

        // Vložení částky 50 na účet.
        account.deposit(50);

        // Ověření, že nový zůstatek je 150.
        assertEquals(150, account.getBalance());
    }

    // Test ověřuje, že deposit ignoruje nulovou částku.
    @Test
    void depositShouldNotChangeBalanceForZeroAmount() {

        // Pokus o vložení nulové částky.
        account.deposit(0);

        // Ověření, že se zůstatek nezměnil.
        assertEquals(100, account.getBalance());
    }

    // Test ověřuje, že deposit ignoruje zápornou částku.
    // Test projde, pokud je záporná částka ignorována a nevyhazuje výjimku
    @Test
    void depositShouldNotChangeBalanceForNegativeAmount() {

        // Pokus o vložení záporné částky.
        account.deposit(-20);

        // Ověření, že zůstatek zůstal beze změny.
        assertEquals(100, account.getBalance());
    }

/*
    @Test
    void testValidDeposit() {
        assertDoesNotThrow(() -> account.deposit(66));
    }

    @Test
    void testNegativeDeposit() {
        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(-33));
    }
*/

    // Test ověřuje, že withdraw odečte platnou částku, pokud je na účtu dost peněz.
    @Test
    void withdrawShouldDecreaseBalanceWhenAmountIsValid() {

        // Výběr částky 40 z účtu.
        account.withdraw(40);

        // Ověření, že nový zůstatek je 60.
        assertEquals(60, account.getBalance());
    }

    // Test ověřuje, že withdraw dovolí vybrat přesně celý zůstatek.
    @Test
    void withdrawShouldAllowTakingWholeBalance() {

        // Výběr celé částky 100.
        account.withdraw(100);

        // Ověření, že po výběru je zůstatek 0.
        assertEquals(0, account.getBalance());
    }

    // Test ověřuje, že není možné vybrat víc, než je aktuální zůstatek.
    @Test
    void withdrawShouldNotChangeBalanceWhenAmountIsGreaterThanBalance() {

        // Pokus o výběr částky vyšší než je stav účtu.
        account.withdraw(150);

        // Ověření, že zůstatek zůstal 100.
        assertEquals(100, account.getBalance());
    }

    // Test ověřuje, že nulový výběr nic nezmění.
    @Test
    void withdrawShouldNotChangeBalanceForZeroAmount() {

        // Pokus o výběr nulové částky.
        account.withdraw(0);

        // Ověření, že zůstatek zůstává stejný.
        assertEquals(100, account.getBalance());
    }

    // Test ověřuje, že záporný výběr nic nezmění.
    @Test
    void withdrawShouldNotChangeBalanceForNegativeAmount() {

        // Pokus o výběr záporné částky.
        account.withdraw(-10);

        // Ověření, že zůstatek zůstává 100.
        assertEquals(100, account.getBalance());
    }
}