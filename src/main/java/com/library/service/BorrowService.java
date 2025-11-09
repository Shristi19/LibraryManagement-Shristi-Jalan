package com.library.service;

import com.library.domain.entity.Book;
import com.library.domain.entity.BorrowRecord;
import com.library.domain.enums.BorrowStatus;
import com.library.domain.entity.User;
import com.library.exception.BusinessException;
import com.library.exception.ResourceNotFoundException;
import com.library.mapper.BorrowRecordMapper;

import com.library.dto.request.BorrowBookRequest;
import com.library.dto.BorrowRecordDto;
import com.library.repository.BookRepository;
import com.library.repository.BorrowRecordRepository;
import com.library.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class BorrowService {

    private final BorrowRecordRepository borrowRecordRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final BorrowRecordMapper borrowRecordMapper;

    @Value("${application.library.default-borrow-period-days}")
    private int defaultBorrowPeriodDays;

    @Value("${application.library.max-books-per-client}")
    private int maxBooksPerClient;

    @Value("${application.library.overdue-fine-per-day}")
    private BigDecimal overdueFinePerDay;

    @Transactional
    public BorrowRecordDto borrowBook(BorrowBookRequest request, String userEmail) {
        log.info("Processing borrow request for book ID: {} by user: {}", request.getBookId(), userEmail);

        User client = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + request.getBookId()));

        // Business rule validations
        long activeBorrows = borrowRecordRepository.countActiveBorrowsByClient(client.getId());
        if (activeBorrows >= maxBooksPerClient) {
            throw new BusinessException("Cannot borrow more than " + maxBooksPerClient + " books at a time");
        }

        if (!book.isAvailable()) {
            throw new BusinessException("Book is not available for borrowing");
        }

        // Check if user already has this book borrowed
        if (borrowRecordRepository.findActiveBorrowRecord(client.getId(), book.getId()).isPresent()) {
            throw new BusinessException("You have already borrowed this book");
        }

        // Create borrow record
        BorrowRecord borrowRecord = BorrowRecord.builder()
                .client(client)
                .book(book)
                .borrowDate(LocalDate.now())
                .dueDate(LocalDate.now().plusDays(defaultBorrowPeriodDays))
                .status(BorrowStatus.BORROWED)
                .notes(request.getNotes())
                .build();

        // Update book availability
        book.decrementAvailableCopies();
        bookRepository.save(book);

        BorrowRecord savedRecord = borrowRecordRepository.save(borrowRecord);
        log.info("Book borrowed successfully: {} by {}", book.getTitle(), client.getEmail());

        return borrowRecordMapper.toDto(savedRecord);
    }

    @Transactional
    public BorrowRecordDto returnBook(Long borrowRecordId, String userEmail) {
        log.info("Processing return for borrow record ID: {}", borrowRecordId);

        BorrowRecord borrowRecord = borrowRecordRepository.findById(borrowRecordId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow record not found"));

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // Verify ownership
        if (!borrowRecord.getClient().getId().equals(user.getId())) {
            throw new BusinessException("You can only return your own borrowed books");
        }

        if (borrowRecord.getStatus() != BorrowStatus.BORROWED) {
            throw new BusinessException("This book has already been returned");
        }

        // Calculate fine if overdue
        borrowRecord.setReturnDate(LocalDate.now());
        if (borrowRecord.isOverdue()) {
            borrowRecord.calculateFine(overdueFinePerDay);
            borrowRecord.setStatus(BorrowStatus.OVERDUE);
        } else {
            borrowRecord.setStatus(BorrowStatus.RETURNED);
        }

        // Update book availability
        Book book = borrowRecord.getBook();
        book.incrementAvailableCopies();
        bookRepository.save(book);

        BorrowRecord updatedRecord = borrowRecordRepository.save(borrowRecord);
        log.info("Book returned successfully: {}", book.getTitle());

        return borrowRecordMapper.toDto(updatedRecord);
    }

    public List<BorrowRecordDto> getClientBorrowHistory(String userEmail) {
        User client = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return borrowRecordRepository.findClientBorrowHistory(client.getId()).stream()
                .map(borrowRecordMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<BorrowRecordDto> getAllBorrowRecords() {
        return borrowRecordRepository.findAll().stream()
                .map(borrowRecordMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<BorrowRecordDto> getOverdueRecords() {
        return borrowRecordRepository.findOverdueRecords(LocalDate.now()).stream()
                .map(borrowRecordMapper::toDto)
                .collect(Collectors.toList());
    }
}
