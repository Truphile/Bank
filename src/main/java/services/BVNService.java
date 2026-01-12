package services;

import data.models.Customer;
import util.BVNGenerator;
import util.BVNValidator;

public class BVNService {
    public Customer createCustomer(String name) {
        String bvn = BVNGenerator.generateBVN();
        BVNValidator.validate(bvn);
        return new Customer(name, bvn);
    }
}
