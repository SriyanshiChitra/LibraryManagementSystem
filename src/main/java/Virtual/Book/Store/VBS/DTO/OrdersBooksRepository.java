package Virtual.Book.Store.VBS.DTO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository 
public interface  OrdersBooksRepository extends JpaRepository<OrdersBooksEntity, Integer> {

    @Query("""
            select coalesce(sum(ob.quantity), 0)
            from OrdersBooksEntity ob
            where ob.bookId = :bookId
              and ob.orderId in (
                  select o.id
                  from OrdersEntity o
                  where o.customerName = :customerName
              )
            """)
    long sumQuantityByCustomerNameAndBookId(
            @Param("customerName") String customerName,
            @Param("bookId") int bookId);

            // Get total book purchased for a specific order
            @Query ("""
            select coalesce(sum(ob.quantity), 0)
            from OrdersBooksEntity ob
          
              where ob.orderId = :orderId
            """)
    long sumtotalBooksInOneOrder(
            @Param("orderId") int orderId
        );
            
}
