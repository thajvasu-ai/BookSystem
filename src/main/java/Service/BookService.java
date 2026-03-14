package Service;

import Repository.BookRepository;
import Repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import Entity.*;

import java.util.List;

public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    public Book addBook(Book book){
        return bookRepository.save(book);
    }

    public Book getBook(Long id){
        return bookRepository.findById(id).orElseThrow();
    }

    public Review addReview(Long bookId, Review review){

        Book book = bookRepository.findById(bookId).orElseThrow();

        review.setBook(book);

        return reviewRepository.save(review);
    }

    public Double getAverageRating(Long bookId){
        return reviewRepository.findAverageRatingByBookId(bookId);
    }

    public List<Book> getBooksByCategory(String category){
        return bookRepository.findByCategories_Name(category);
    }
}
