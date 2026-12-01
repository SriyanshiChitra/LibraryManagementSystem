package Virtual.Book.Store.VBS.Service;

import Virtual.Book.Store.VBS.DTO.Customer;
import Virtual.Book.Store.VBS.DTO.CustomerDTO;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

private final CustomerDTO customerDTO;

    public CustomerService(CustomerDTO customerDTO) {
        this.customerDTO = customerDTO;
    }

    public Customer findByEmail(String email) {
        return customerDTO.findByEmail(email);
    }

    public Customer saveCustomer(Customer customer) {
        return customerDTO.save(customer);
    }

    public Customer getCustomerById(int customerId) {
        return customerDTO.findById(customerId).orElse(null);
    }


}
