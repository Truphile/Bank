import data.models.Account;
import data.models.Bank;
import data.models.Customer;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CustomerTest {

    @Test
    public void customerUserIsCreated_HasNoAccounts_Test() {
        Customer customer = new Customer("11223344556","Bolaji");
        assertTrue(customer.getAccounts().isEmpty());
    }

    @Test
    public void Customer_CanAddAccount_Test(){
        Customer customer = new Customer("11223344556","Bolaji");
        customer.addAccount(new Account("1",new Bank("011","FB")));
        assertEquals(1,customer.getAccounts().size());

    }
}
