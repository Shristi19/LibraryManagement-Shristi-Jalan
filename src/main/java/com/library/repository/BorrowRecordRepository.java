package com.library.repository;



import com.library.domain.entity.BorrowRecord;
import com.library.domain.enums.BorrowStatus;
import com.library.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.library.domain.entity.Book;


@Repository
public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    List<BorrowRecord> findByClient(User client);

    List<BorrowRecord> findByBook(Book book);

    List<BorrowRecord> findByStatus(BorrowStatus status);

    @Query("SELECT br FROM BorrowRecord br WHERE br.client.id = :clientId AND br.status = :status")
    List<BorrowRecord> findByClientIdAndStatus(Long clientId, BorrowStatus status);

    @Query("SELECT COUNT(br) FROM BorrowRecord br WHERE br.client.id = :clientId AND br.status = 'BORROWED'")
    long countActiveBorrowsByClient(Long clientId);

    @Query("SELECT br FROM BorrowRecord br WHERE br.status = 'BORROWED' AND br.dueDate < :date")
    List<BorrowRecord> findOverdueRecords(LocalDate date);

    @Query("SELECT br FROM BorrowRecord br WHERE " +
            "br.client.id = :clientId AND br.book.id = :bookId AND br.status = 'BORROWED'")
    Optional<BorrowRecord> findActiveBorrowRecord(Long clientId, Long bookId);

    @Query("SELECT br FROM BorrowRecord br WHERE br.client.id = :clientId ORDER BY br.borrowDate DESC")
    List<BorrowRecord> findClientBorrowHistory(Long clientId);

    @Query("SELECT br FROM BorrowRecord br WHERE br.book.id = :bookId ORDER BY br.borrowDate DESC")
    List<BorrowRecord> findBookBorrowHistory(Long bookId);

    @Query("SELECT br FROM BorrowRecord br WHERE " +
            "br.borrowDate BETWEEN :startDate AND :endDate ORDER BY br.borrowDate DESC")
    List<BorrowRecord> findBorrowRecordsBetweenDates(LocalDate startDate, LocalDate endDate);

    @Query("SELECT COUNT(br) FROM BorrowRecord br WHERE br.status = 'BORROWED'")
    long countCurrentBorrows();

    @Query("SELECT COUNT(br) FROM BorrowRecord br WHERE br.status = 'OVERDUE'")
    long countOverdueBooks();
}
