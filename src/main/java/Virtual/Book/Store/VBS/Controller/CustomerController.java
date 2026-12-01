package Virtual.Book.Store.VBS.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Virtual.Book.Store.VBS.DTO.Customer;
import Virtual.Book.Store.VBS.DTO.CustomerDTO;
import Virtual.Book.Store.VBS.Service.CustomerService;

@RestController
@RequestMapping ("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @PostMapping
    public String createCustomer(@RequestBody Customer customer) {
        customerService.saveCustomer(customer);
        return "Customer created successfully";
    }
}
