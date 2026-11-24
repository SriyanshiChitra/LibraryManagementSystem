package Virtual.Book.Store.VBS.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import Virtual.Book.Store.VBS.DTO.BookEntity;
import Virtual.Book.Store.VBS.DTO.BooksRepository;

@Service 
public class BooksService {
    private final BooksRepository bookRepository;

    public BooksService(BooksRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void saveBook(BookEntity book) {
        bookRepository.save(book);
    }

    public BookEntity getBookById(int bookId) {
        return bookRepository.findById(bookId).orElse(null);
    }

    public List<BookEntity> getAllBooks() {
        return bookRepository.findAll();
    }
}
