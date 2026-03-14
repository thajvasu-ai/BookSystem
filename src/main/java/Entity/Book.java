package Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max=100)
    private String title;

    @NotBlank
    private String author;

    private LocalDate publishedDate;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    @OneToMany(mappedBy="book", cascade=CascadeType.ALL)
    private List<Review> reviews;

    @ManyToMany
    @JoinTable(
            name="book_category",
            joinColumns=@JoinColumn(name="book_id"),
            inverseJoinColumns=@JoinColumn(name="category_id")
    )
    private List<Category> categories;

    @OneToOne(cascade=CascadeType.ALL)
    private BookDetail bookDetail;
}
