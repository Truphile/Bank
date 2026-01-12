import data.models.Customer;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CustomerTest {

    @Test
    public void customerUserIsCreated_HasNoAccounts() {
        Customer customer = new Customer("11223344556","Bolaji");
        assertTrue(customer.getAccounts().isEmpty());
    }
}
