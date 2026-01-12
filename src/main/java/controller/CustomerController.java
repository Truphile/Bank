package controller;

import data.models.Customer;
import dtos.CreateCustomerRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import services.BVNService;

@RestController
@RequiredArgsConstructor
public class CustomerController {

    private final BVNService bvnService;

    @PostMapping
    public Customer create(@RequestBody CreateCustomerRequest request) {
        return bvnService.createCustomer(request.getName());
    }
}
