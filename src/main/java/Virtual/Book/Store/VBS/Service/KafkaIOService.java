package Virtual.Book.Store.VBS.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import Virtual.Book.Store.VBS.DTO.BookEntity;
import Virtual.Book.Store.VBS.DTO.BooksRepository;
import Virtual.Book.Store.VBS.DTO.OrderEventKafka;
import Virtual.Book.Store.VBS.DTO.OrdersBooksEntity;
import Virtual.Book.Store.VBS.DTO.OrdersEntity;

@Service
public class KafkaIOService {
    
    private final KafkaTemplate<String, OrderEventKafka> kafkaTemplate;
    private final BooksRepository booksRepository;

    public KafkaIOService(
        KafkaTemplate<String, OrderEventKafka> kafkaTemplate,
        BooksRepository booksRepository) {
    this.kafkaTemplate = kafkaTemplate;
    this.booksRepository = booksRepository;
}

    
    public void sendMessage(OrdersEntity orders, List<OrdersBooksEntity> ordersBooksEntity){
       
        List<OrderEventKafka.OrderItem> items = new ArrayList<>();

for (OrdersBooksEntity orderBook : ordersBooksEntity) {
    BookEntity book = booksRepository.findById(orderBook.getBookId())
            .orElseThrow(() ->
                    new IllegalArgumentException("Book not found: " + orderBook.getBookId()));

    items.add(new OrderEventKafka.OrderItem(
            book.getId(),
            book.getTitle(),
            orderBook.getQuantity(),
            book.getPrice()));
}

OrderEventKafka orderEventKafka = new OrderEventKafka(
        orders.getId(),
        orders.getCustomerName(),
        orders.getTotalQuantity(),
        orders.getTotalPrice(),
        items);

        kafkaTemplate.send("orders.created",
        String.valueOf(orderEventKafka.orderId()),
        orderEventKafka);
    };

}
