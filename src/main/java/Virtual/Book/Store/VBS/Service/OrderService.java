package Virtual.Book.Store.VBS.Service;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import Virtual.Book.Store.VBS.DTO.BookEntity;
import Virtual.Book.Store.VBS.DTO.BooksRepository;
import Virtual.Book.Store.VBS.DTO.InputOrderDTO;
import Virtual.Book.Store.VBS.DTO.OrdersBooksEntity;
import Virtual.Book.Store.VBS.DTO.OrdersBooksRepository;
import Virtual.Book.Store.VBS.DTO.OrdersEntity;
import Virtual.Book.Store.VBS.DTO.OrdersRepository;
import jakarta.transaction.Transactional;

@Service 
public class OrderService {

    private final KafkaIOService kafkaIOService;
    List<OrdersBooksEntity> obe= new ArrayList<>();
    private final OrdersRepository ordersRepository;
    private final OrdersBooksRepository ordersBooksRepository;
    private final BooksRepository booksRepository;

   public OrderService(
        OrdersRepository ordersRepository,
        OrdersBooksRepository ordersBooksRepository,
        BooksRepository booksRepository,
        KafkaIOService kafkaIOService) {
    this.ordersRepository = ordersRepository;
    this.ordersBooksRepository = ordersBooksRepository;
    this.booksRepository = booksRepository;
    this.kafkaIOService = kafkaIOService;
}

    private void saveOrder(OrdersEntity order) {
        ordersRepository.save(order);
    }
    public Optional<OrdersEntity> getOrderById(int orderId) {
        return ordersRepository.findById(orderId);
    }

    public Optional<OrdersEntity> getOrderByCustomerName(String customerName) {
        return ordersRepository.findByCustomerName(customerName);
    }

    public List<OrdersEntity> getAllOrders(){
        return ordersRepository.findAll();
    }
    @Transactional 
    public void createOrder(InputOrderDTO inputOrderDTO1) {
        OrdersEntity order = new OrdersEntity();
        order.setCustomerName(inputOrderDTO1.getCustomerName());
        order.setTotalQuantity(inputOrderDTO1.getBooksQuantityDTO().stream().mapToInt(InputOrderDTO.InputBooksQuantityDTO::getQuantity).sum());
        order.setTotalPrice(inputOrderDTO1.getBooksQuantityDTO().stream()
                .mapToDouble(dto -> dto.getQuantity() * booksRepository.findById(dto.getBookId())
                        .orElseThrow(() -> new IllegalArgumentException(
                                "Book not found: " + dto.getBookId()))
                        .getPrice())
                .sum());
                order.setOrderStatus("New");
                order.setOrderDate(Date.valueOf(LocalDate.now()));
        OrdersEntity savedOrder = ordersRepository.save(order);
     for (InputOrderDTO.InputBooksQuantityDTO bookQuantity : inputOrderDTO1.getBooksQuantityDTO()) {
            OrdersBooksEntity orderBook = new OrdersBooksEntity();
            orderBook.setOrderId(savedOrder.getId());
            orderBook.setBookId(bookQuantity.getBookId());
            orderBook.setQuantity(bookQuantity.getQuantity());
            obe.add(orderBook);
            ordersBooksRepository.save(orderBook);
          }
          kafkaIOService.sendMessage(savedOrder,obe);
    }
}
