package com.library.mapper;

import com.library.domain.entity.BorrowRecord;
import com.library.dto.BorrowRecordDto;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BorrowRecordMapper {

    private final UserMapper userMapper;
    private final BookMapper bookMapper;

    public BorrowRecordDto toDto(BorrowRecord borrowRecord) {
        if (borrowRecord == null) {
            return null;
        }

        return BorrowRecordDto.builder()
                .id(borrowRecord.getId())
                .client(userMapper.toDto(borrowRecord.getClient()))
                .book(bookMapper.toDto(borrowRecord.getBook()))
                .borrowDate(borrowRecord.getBorrowDate())
                .dueDate(borrowRecord.getDueDate())
                .returnDate(borrowRecord.getReturnDate())
                .status(borrowRecord.getStatus())
                .fine(borrowRecord.getFine())
                .notes(borrowRecord.getNotes())
                .approvedBy(borrowRecord.getApprovedBy() != null ? userMapper.toDto(borrowRecord.getApprovedBy()) : null)
                .approvedAt(borrowRecord.getApprovedAt())
                .overdue(borrowRecord.isOverdue())
                .daysOverdue(borrowRecord.getDaysOverdue())
                .build();
    }
}
