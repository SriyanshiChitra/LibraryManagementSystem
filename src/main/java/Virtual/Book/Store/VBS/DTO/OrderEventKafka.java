package Virtual.Book.Store.VBS.DTO;

import java.util.List;

public record OrderEventKafka(
        int orderId,
        String customerName,
        int totalQuantity,
        double totalPrice,
        List<OrderItem> items) {

   public record OrderItem(int bookId, String bookName, int quantity, double unitPrice) {}

}