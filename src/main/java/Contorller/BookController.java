package Contorller;

import Service.BookService;
import Entity.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id){
        return bookService.getBook(id);
    }

    @PostMapping("/{id}/reviews")
    public Review addReview(@PathVariable Long id,
                            @RequestBody Review review){
        return bookService.addReview(id,review);
    }

    @GetMapping("/{id}/rating")
    public Double getRating(@PathVariable Long id){
        return bookService.getAverageRating(id);
    }

    @GetMapping
    public List<Book> getBooksByCategory(@RequestParam String category){
        return bookService.getBooksByCategory(category);
    }
}
