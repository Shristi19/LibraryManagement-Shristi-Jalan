package com.library.controller;

import com.library.dto.response.ApiResponse;
import com.library.dto.BookDto;
import com.library.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
@Tag(name = "Books", description = "Book management endpoints")
public class BookController {

    private final BookService bookService;

    @GetMapping
    @Operation(summary = "Get all books", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<List<BookDto>>> getAllBooks() {
        List<BookDto> books = bookService.getAllBooks();
        return ResponseEntity.ok(ApiResponse.success(books));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get book by ID", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<BookDto>> getBookById(@PathVariable Long id) {
        BookDto book = bookService.getBookById(id);
        return ResponseEntity.ok(ApiResponse.success(book));
    }

    @GetMapping("/available")
    @Operation(summary = "Get all available books")
    public ResponseEntity<ApiResponse<List<BookDto>>> getAvailableBooks() {
        List<BookDto> books = bookService.getAvailableBooks();
        return ResponseEntity.ok(ApiResponse.success(books));
    }

    @GetMapping("/search")
    @Operation(summary = "Search books by title, author, or ISBN")
    public ResponseEntity<ApiResponse<List<BookDto>>> searchBooks(
            @RequestParam String query
    ) {
        List<BookDto> books = bookService.searchBooks(query);
        return ResponseEntity.ok(ApiResponse.success(books));
    }

    @GetMapping("/genres")
    @Operation(summary = "Get all genres", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<List<String>>> getAllGenres() {
        List<String> genres = bookService.getAllGenres();
        return ResponseEntity.ok(ApiResponse.success(genres));
    }

    @GetMapping("/authors")
    @Operation(summary = "Get all authors", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<List<String>>> getAllAuthors() {
        List<String> authors = bookService.getAllAuthors();
        return ResponseEntity.ok(ApiResponse.success(authors));
    }
}
