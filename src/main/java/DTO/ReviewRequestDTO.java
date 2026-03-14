package DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewRequestDTO {

    @Min(1)
    @Max(5)
    private Integer rating;

    private String comment;

    @NotBlank
    private String reviewerName;
}
