package Virtual.Book.Store.VBS;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import Virtual.Book.Store.VBS.DTO.BookEntity;
import Virtual.Book.Store.VBS.DTO.BooksRepository;
import Virtual.Book.Store.VBS.DTO.InputOrderDTO;
import Virtual.Book.Store.VBS.DTO.OrdersBooksEntity;
import Virtual.Book.Store.VBS.DTO.OrdersBooksRepository;
import Virtual.Book.Store.VBS.DTO.OrdersEntity;
import Virtual.Book.Store.VBS.DTO.OrdersRepository;
import Virtual.Book.Store.VBS.Service.KafkaIOService;
import Virtual.Book.Store.VBS.Service.OrderService;

class OrderServiceTest {

    @Test
    void createOrderSavesOrderAndEachBookLine() {
        OrdersRepository orders = mock(OrdersRepository.class);
        OrdersBooksRepository orderBooks = mock(OrdersBooksRepository.class);
        BooksRepository books = mock(BooksRepository.class);
        KafkaIOService kafkaIOService = mock(KafkaIOService.class);

        when(books.findById(2)).thenReturn(Optional.of(bookWithPrice(5.0)));
        when(books.findById(3)).thenReturn(Optional.of(bookWithPrice(4.0)));
        when(orders.save(any(OrdersEntity.class))).thenAnswer(invocation -> {
            OrdersEntity saved = invocation.getArgument(0);
            saved.setId(42);
            return saved;
        });

        OrderService service = new OrderService(orders, orderBooks, books, kafkaIOService);
        InputOrderDTO request = new InputOrderDTO(
                "Sriyanshi",
                List.of(
                        new InputOrderDTO.InputBooksQuantityDTO(2, 10),
                        new InputOrderDTO.InputBooksQuantityDTO(3, 13)));

        service.createOrder(request);

        var orderCaptor = org.mockito.ArgumentCaptor.forClass(OrdersEntity.class);
        verify(orders).save(orderCaptor.capture());
        assertEquals("Sriyanshi", orderCaptor.getValue().getCustomerName());
        assertEquals(23, orderCaptor.getValue().getTotalQuantity());
        assertEquals(102.0, orderCaptor.getValue().getTotalPrice(), 0.001);

        var lineCaptor = org.mockito.ArgumentCaptor.forClass(OrdersBooksEntity.class);
        verify(orderBooks, times(2)).save(lineCaptor.capture());
        assertEquals(List.of(10, 13),
                lineCaptor.getAllValues().stream()
                        .map(OrdersBooksEntity::getQuantity)
                        .toList());
        assertEquals(List.of(42, 42),
                lineCaptor.getAllValues().stream()
                        .map(OrdersBooksEntity::getOrderId)
                        .toList());
    }

    private static BookEntity bookWithPrice(double price) {
        BookEntity book = new BookEntity();
        book.setPrice(price);
        return book;
    }
}