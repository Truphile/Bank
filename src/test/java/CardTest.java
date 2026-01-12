import data.models.Account;
import data.models.Bank;
import data.models.Card;
import org.junit.Test;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;

public class CardTest {

    @Test
    public void CardISLInkedToAccount_Test() {
        Account account = new Account("1",new Bank("011","FB"));
        Card card = new Card("1235",account, BigDecimal.TEN);
        assertEquals(account,card.getAccount());
    }
}
