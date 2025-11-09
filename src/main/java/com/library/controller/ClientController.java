package com.library.controller;

import com.library.dto.response.ApiResponse;
import com.library.dto.request.BorrowBookRequest;
import com.library.dto.BorrowRecordDto;
import com.library.service.BorrowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/client")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Client", description = "Client-specific operations for borrowing and returning books")
public class ClientController {

    private final BorrowService borrowService;

    @PostMapping("/borrow")
    @Operation(summary = "Borrow a book",security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<BorrowRecordDto>> borrowBook(
            @Valid @RequestBody BorrowBookRequest request,
            Authentication authentication
    ) {
        String userEmail = authentication.getName();
        BorrowRecordDto record = borrowService.borrowBook(request, userEmail);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Book borrowed successfully", record));
    }

    @PostMapping("/return/{borrowRecordId}")
    @Operation(summary = "Return a borrowed book", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<BorrowRecordDto>> returnBook(
            @PathVariable Long borrowRecordId,
            Authentication authentication
    ) {
        String userEmail = authentication.getName();
        BorrowRecordDto record = borrowService.returnBook(borrowRecordId, userEmail);
        return ResponseEntity.ok(ApiResponse.success("Book returned successfully", record));
    }

    @GetMapping("/history")
    @Operation(summary = "Get borrowing history", security = @SecurityRequirement(name = "bearerAuth"))
    public ResponseEntity<ApiResponse<List<BorrowRecordDto>>> getBorrowHistory(
            Authentication authentication
    ) {
        String userEmail = authentication.getName();
        log.info("Getting borrowing history for user {}", userEmail);
        List<BorrowRecordDto> history = borrowService.getClientBorrowHistory(userEmail);
        return ResponseEntity.ok(ApiResponse.success(history));
    }
}
