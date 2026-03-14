package Entity;

import jakarta.persistence.*;

public class BookDetail {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String isbn;

    private Integer pageCount;

    private String publisher;
}
