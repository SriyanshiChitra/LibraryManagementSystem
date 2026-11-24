package Virtual.Book.Store.VBS.DTO;

import java.util.List;

import lombok.Data;

@Data 
public class InputOrderDTO {
    private final String customerName;
    private final List<InputBooksQuantityDTO> booksQuantityDTO;

    @Data 
    public static class InputBooksQuantityDTO {
        private final int bookId;
        private final int quantity;
    }

}
