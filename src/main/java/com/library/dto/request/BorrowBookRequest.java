package com.library.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// BorrowBookRequest.java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BorrowBookRequest {
    @NotNull(message = "Book ID is required")
    private Long bookId;

    @Size(max = 500, message = "Notes must not exceed 500 characters")
    private String notes;
}
