package Virtual.Book.Store.VBS.DTO;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerDTO extends JpaRepository<Customer, Integer> {
    Customer findByEmail(String email);
}
