package DTO;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookRequestDTO {
    @NotBlank
    @Size(max = 100)
    private String title;

    @NotBlank
    private String author;

    private String genre;

}
