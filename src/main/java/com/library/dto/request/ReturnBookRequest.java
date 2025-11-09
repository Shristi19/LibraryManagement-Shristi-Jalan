package com.library.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// ReturnBookRequest.java
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReturnBookRequest {
    @NotNull(message = "Borrow record ID is required")
    private Long borrowRecordId;

    @Size(max = 500, message = "Notes must not exceed 500 characters")
    private String notes;
}
