package Virtual.Book.Store.VBS.DTO;

import org.springframework.stereotype.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
@Repository 
public interface OrdersRepository extends JpaRepository<OrdersEntity, Integer> {

    Optional<OrdersEntity> findByCustomerName(String customerName);
    
}
