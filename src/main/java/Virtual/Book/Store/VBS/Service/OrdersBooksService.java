package Virtual.Book.Store.VBS.Service;

import org.springframework.stereotype.Service;

import Virtual.Book.Store.VBS.DTO.OrdersBooksRepository;

@Service    
public class OrdersBooksService {
    private final OrdersBooksRepository ordersBooksRepository;

    public OrdersBooksService(OrdersBooksRepository ordersBooksRepository) {
        this.ordersBooksRepository = ordersBooksRepository;
    }
        
    public long getQuantityPurchasedByCustomerForBook(String customerName, int bookId) {
        return ordersBooksRepository.sumQuantityByCustomerNameAndBookId(customerName, bookId);
    }

    public long getTotalBooksInOneOrder(int orderId) {
        return ordersBooksRepository.sumtotalBooksInOneOrder(orderId);
    }
}