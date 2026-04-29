import java.math.BigDecimal;

public class BankAccountTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(new BigDecimal("1000.50"));

        account.deposit(new BigDecimal("250.75"));
        account.withdraw(new BigDecimal("100.25"));

        System.out.println(account);
    }
}
// why BigDecimal over double:

//double uses binary floating point which cannot represent most decimal fractions exactly, causing rounding errors in financial calculations (e.g. 0.1 + 0.2 gives 0.30000000000000004). BigDecimal stores numbers with exact decimal precision, making it reliable for money.