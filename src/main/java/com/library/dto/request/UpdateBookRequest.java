package com.library.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// UpdateBookRequest.java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateBookRequest {
    @Size(max = 500, message = "Title must not exceed 500 characters")
    private String title;

    @Size(max = 200, message = "Author name must not exceed 200 characters")
    private String author;

    @Size(max = 100, message = "Publisher name must not exceed 100 characters")
    private String publisher;

    @Min(value = 1000, message = "Publication year must be valid")
    @Max(value = 9999, message = "Publication year must be valid")
    private Integer publicationYear;

    @Size(max = 100, message = "Genre must not exceed 100 characters")
    private String genre;

    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;

    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private java.math.BigDecimal price;

    private String imageUrl;

    private Boolean active;
}
