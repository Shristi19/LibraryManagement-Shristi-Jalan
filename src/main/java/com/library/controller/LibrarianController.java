package com.library.controller;

import com.library.dto.*;
import com.library.dto.request.CreateBookRequest;
import com.library.dto.request.UpdateBookRequest;
import com.library.dto.response.ApiResponse;
import com.library.service.BookService;
import com.library.service.BorrowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/v1/librarian")
@RequiredArgsConstructor
@PreAuthorize("hasRole('LIBRARIAN')")
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Librarian", description = "Librarian-specific operations")
@Slf4j
public class LibrarianController {

    private final BookService bookService;
    private final BorrowService borrowService;

    @PostMapping("/books")
    @Operation(summary = "Add a new book to the library", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<BookDto>> createBook(
            @Valid @RequestBody CreateBookRequest request
    ) {
        BookDto book = bookService.createBook(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Book added successfully", book));
    }

    @PutMapping("/books/{id}")
    @Operation(summary = "Update book details", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<BookDto>> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookRequest request
    ) {
        BookDto book = bookService.updateBook(id, request);
        return ResponseEntity.ok(ApiResponse.success("Book updated successfully", book));
    }

    @DeleteMapping("/books/{id}")
    @Operation(summary = "Remove a book from the library", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok(ApiResponse.success("Book removed successfully", null));
    }

    @GetMapping("/borrow-records")
    @Operation(summary = "Get all borrow records", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<List<BorrowRecordDto>>> getAllBorrowRecords() {
        List<BorrowRecordDto> records = borrowService.getAllBorrowRecords();
        return ResponseEntity.ok(ApiResponse.success(records));
    }

    @GetMapping("/borrow-records/overdue")
    @Operation(summary = "Get all overdue records", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<List<BorrowRecordDto>>> getOverdueRecords() {
        List<BorrowRecordDto> records = borrowService.getOverdueRecords();
        return ResponseEntity.ok(ApiResponse.success(records));
    }
}
