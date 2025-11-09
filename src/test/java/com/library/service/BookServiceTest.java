package com.library.service;

import com.library.domain.entity.Book;
import com.library.dto.BookDto;
import com.library.dto.request.CreateBookRequest;
import com.library.exception.ResourceAlreadyExistsException;
import com.library.exception.ResourceNotFoundException;
import com.library.mapper.BookMapper;
import com.library.repository.BookRepository;
import com.library.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Book Service Tests")
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BookMapper bookMapper;

    @InjectMocks
    private BookService bookService;

    private CreateBookRequest createBookRequest;
    private Book book;
    private BookDto bookDto;

    @BeforeEach
    void setUp() {
        createBookRequest = CreateBookRequest.builder()
                .isbn("9780134685991")
                .title("Effective Java")
                .author("Joshua Bloch")
                .publisher("Addison-Wesley")
                .publicationYear(2018)
                .genre("Programming")
                .description("Best practices guide")
                .totalCopies(5)
                .price(new BigDecimal("45.99"))
                .build();

        book = Book.builder()
                .isbn("9780134685991")
                .title("Effective Java")
                .author("Joshua Bloch")
                .publisher("Addison-Wesley")
                .publicationYear(2018)
                .genre("Programming")
                .description("Best practices guide")
                .totalCopies(5)
                .availableCopies(5)
                .price(new BigDecimal("45.99"))
                .active(true)
                .build();

        bookDto = BookDto.builder()
                .id(1L)
                .isbn("9780134685991")
                .title("Effective Java")
                .author("Joshua Bloch")
                .build();
    }

    @Test
    @DisplayName("Should create book successfully")
    void shouldCreateBookSuccessfully() {
        // Given
        when(bookRepository.existsByIsbn(createBookRequest.getIsbn())).thenReturn(false);
        when(bookRepository.save(any(Book.class))).thenReturn(book);
        when(bookMapper.toDto(book)).thenReturn(bookDto);

        // When
        BookDto result = bookService.createBook(createBookRequest);

        // Then
        assertNotNull(result);
        assertEquals(bookDto.getIsbn(), result.getIsbn());
        verify(bookRepository, times(1)).existsByIsbn(createBookRequest.getIsbn());
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    @DisplayName("Should throw exception when book already exists")
    void shouldThrowExceptionWhenBookAlreadyExists() {
        // Given
        when(bookRepository.existsByIsbn(createBookRequest.getIsbn())).thenReturn(true);

        // When & Then
        assertThrows(ResourceAlreadyExistsException.class, () ->
                bookService.createBook(createBookRequest)
        );
        verify(bookRepository, never()).save(any(Book.class));
    }

    @Test
    @DisplayName("Should get book by ID successfully")
    void shouldGetBookByIdSuccessfully() {
        // Given
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(bookMapper.toDto(book)).thenReturn(bookDto);

        // When
        BookDto result = bookService.getBookById(1L);

        // Then
        assertNotNull(result);
        assertEquals(bookDto.getIsbn(), result.getIsbn());
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw exception when book not found")
    void shouldThrowExceptionWhenBookNotFound() {
        // Given
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(ResourceNotFoundException.class, () ->
                bookService.getBookById(1L)
        );
    }
}
