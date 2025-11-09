package com.library.service;

import com.library.domain.entity.Book;
import com.library.domain.entity.BorrowRecord;
import com.library.domain.entity.User;
import com.library.domain.enums.BorrowStatus;
import com.library.domain.enums.UserRole;
import com.library.exception.BusinessException;
import com.library.mapper.BorrowRecordMapper;
import com.library.dto.request.BorrowBookRequest;
import com.library.dto.BorrowRecordDto;
import com.library.repository.BookRepository;
import com.library.repository.BorrowRecordRepository;
import com.library.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Borrow Service Tests")
class BorrowServiceTest {

    @Mock
    private BorrowRecordRepository borrowRecordRepository;

    @Mock
    private BookRepository bookRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BorrowRecordMapper borrowRecordMapper;

    @InjectMocks
    private BorrowService borrowService;

    private User client;
    private Book book;
    private BorrowBookRequest borrowRequest;
    private BorrowRecord borrowRecord;
    private BorrowRecordDto borrowRecordDto;

    @BeforeEach
    void setUp() {
        // Set configuration values
        ReflectionTestUtils.setField(borrowService, "defaultBorrowPeriodDays", 14);
        ReflectionTestUtils.setField(borrowService, "maxBooksPerClient", 5);
        ReflectionTestUtils.setField(borrowService, "overdueFinePerDay", new BigDecimal("1.00"));

        client = User.builder()

                .email("client@test.com")
                .firstName("Test")
                .lastName("Client")
                .role(UserRole.CLIENT)
                .active(true)
                .build();

        book = Book.builder()

                .isbn("9780134685991")
                .title("Effective Java")
                .author("Joshua Bloch")
                .totalCopies(5)
                .availableCopies(5)
                .active(true)
                .build();

        borrowRequest = BorrowBookRequest.builder()
                .bookId(1L)
                .notes("Test borrow")
                .build();

        borrowRecord = BorrowRecord.builder()

                .client(client)
                .book(book)
                .borrowDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(14))
                .status(BorrowStatus.BORROWED)
                .build();

        borrowRecordDto = new BorrowRecordDto();
    }

    @Test
    @DisplayName("Should borrow book successfully")
    void shouldBorrowBookSuccessfully() {
        // Given
        when(userRepository.findByEmail(client.getEmail())).thenReturn(Optional.of(client));
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(borrowRecordRepository.countActiveBorrowsByClient(client.getId())).thenReturn(0L);
        when(borrowRecordRepository.findActiveBorrowRecord(client.getId(), book.getId())).thenReturn(Optional.empty());
        when(borrowRecordRepository.save(any(BorrowRecord.class))).thenReturn(borrowRecord);
        when(borrowRecordMapper.toDto(borrowRecord)).thenReturn(borrowRecordDto);

        // When
        BorrowRecordDto result = borrowService.borrowBook(borrowRequest, client.getEmail());

        // Then
        assertNotNull(result);
        verify(borrowRecordRepository, times(1)).save(any(BorrowRecord.class));
        verify(bookRepository, times(1)).save(book);
        assertEquals(4, book.getAvailableCopies());
    }

    @Test
    @DisplayName("Should throw exception when client exceeds borrow limit")
    void shouldThrowExceptionWhenExceedsBorrowLimit() {
        // Given
        when(userRepository.findByEmail(client.getEmail())).thenReturn(Optional.of(client));
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(borrowRecordRepository.countActiveBorrowsByClient(client.getId())).thenReturn(5L);

        // When & Then
        assertThrows(BusinessException.class, () ->
                borrowService.borrowBook(borrowRequest, client.getEmail())
        );
        verify(borrowRecordRepository, never()).save(any(BorrowRecord.class));
    }

    @Test
    @DisplayName("Should throw exception when book not available")
    void shouldThrowExceptionWhenBookNotAvailable() {
        // Given
        book.setAvailableCopies(0);
        when(userRepository.findByEmail(client.getEmail())).thenReturn(Optional.of(client));
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(borrowRecordRepository.countActiveBorrowsByClient(client.getId())).thenReturn(0L);

        // When & Then
        assertThrows(BusinessException.class, () ->
                borrowService.borrowBook(borrowRequest, client.getEmail())
        );
        verify(borrowRecordRepository, never()).save(any(BorrowRecord.class));
    }


}
