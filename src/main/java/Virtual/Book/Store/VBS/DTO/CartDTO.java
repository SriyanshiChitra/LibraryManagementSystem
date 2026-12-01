package Virtual.Book.Store.VBS.DTO;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CartDTO extends JpaRepository<Cart, Integer> {
    Cart findByCustomerId(int customerId);

}