import data.models.Account;
import data.models.Bank;
import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;

public class AccountTest {

    @Test
    public void account_creditedAmountIncreasesBalance_Test() {
        Account account = new Account("1",new Bank("011","FB"));
        account.credit(BigDecimal.valueOf(1000));
        assertEquals(BigDecimal.valueOf(1000), account.getBalance());
    }

    @Test
    public void account_debitedAmountDecreasesBalance_Test() {
        Account account = new Account("1",new Bank("011","FB"));
        account.credit(BigDecimal.valueOf(1000));
        assertEquals(BigDecimal.valueOf(1000), account.getBalance());

        account.debit(BigDecimal.valueOf(500));
        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }
}
