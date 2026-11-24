package Virtual.Book.Store.VBS.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Virtual.Book.Store.VBS.DTO.BookEntity;
import Virtual.Book.Store.VBS.Service.BooksService;

@RestController 
@RequestMapping ("/books")
public class BooksController {
    private final BooksService bookService;

    public BooksController(BooksService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public String addBook(@RequestBody BookEntity book) {
        bookService.saveBook(book);
        return "Book added successfully";
    }

    @GetMapping("/{bookId}")
    public BookEntity getBookById(@PathVariable int bookId) {
        return bookService.getBookById(bookId);
    }

    @GetMapping("/all")
    public List<BookEntity> getAllBooks() {
        return bookService.getAllBooks();
    }
}
