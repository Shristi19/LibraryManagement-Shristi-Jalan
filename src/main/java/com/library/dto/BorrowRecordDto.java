package com.library.dto;


import com.library.domain.enums.BorrowStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BorrowRecordDto {
    private Long id;
    private UserDto client;
    private BookDto book;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private BorrowStatus status;
    private BigDecimal fine;
    private String notes;
    private UserDto approvedBy;
    private LocalDateTime approvedAt;
    private Boolean overdue;
    private Long daysOverdue;
}
