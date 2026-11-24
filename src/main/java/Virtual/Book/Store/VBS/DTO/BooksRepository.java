package Virtual.Book.Store.VBS.DTO;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository 
public interface BooksRepository extends JpaRepository<BookEntity, Integer> {
    
}
