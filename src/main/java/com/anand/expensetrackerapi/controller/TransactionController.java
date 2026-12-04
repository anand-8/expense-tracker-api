
package com.anand.expensetrackerapi.controller;

import com.anand.expensetrackerapi.dto.TransactionRequest;
import com.anand.expensetrackerapi.dto.TransactionResponse;
import com.anand.expensetrackerapi.entity.Transaction;
import com.anand.expensetrackerapi.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.anand.expensetrackerapi.dto.FinancialSummaryResponse;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // Create transaction
    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @Valid @RequestBody TransactionRequest request,
            @RequestParam Long userId) {

        Transaction transaction = new Transaction();

        transaction.setAmount(request.amount());
        transaction.setDescription(request.description());
        transaction.setCategory(request.category());
        transaction.setType(request.type());
        transaction.setTransactionDate(request.transactionDate());

        Transaction savedTransaction =
                transactionService.createTransaction(transaction, userId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapToResponse(savedTransaction));
    }






    // Get all transactions for a user

    @GetMapping
    public ResponseEntity<Map<String, Object>> getUserTransactions(
            @RequestParam Long userId,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "transactionDate") String sortBy,
            @RequestParam(defaultValue = "DESC") String direction
    ) {

        Page<Transaction> transactionPage =
                transactionService.getUserTransactions(
                        userId,
                        startDate,
                        endDate,
                        page,
                        size,
                        sortBy,
                        direction
                );

        List<TransactionResponse> response =
                transactionPage.getContent()
                        .stream()
                        .map(this::mapToResponse)
                        .toList();

        Map<String, Object> result = new LinkedHashMap<>();

        result.put("transactions", response);
        result.put("currentPage", transactionPage.getNumber());
        result.put("pageSize", transactionPage.getSize());
        result.put("totalElements", transactionPage.getTotalElements());
        result.put("totalPages", transactionPage.getTotalPages());
        result.put("lastPage", transactionPage.isLast());

        return ResponseEntity.ok(result);
    }






    // Get transaction by ID
    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(
            @PathVariable Long id,
            @RequestParam Long userId) {

        Transaction transaction =
                transactionService.getTransactionById(id, userId);

        return ResponseEntity.ok(mapToResponse(transaction));
    }





    // Update transaction
    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponse> updateTransaction(
            @PathVariable Long id,
            @Valid @RequestBody TransactionRequest request,
            @RequestParam Long userId) {

        Transaction updatedTransaction = new Transaction();

        updatedTransaction.setAmount(request.amount());
        updatedTransaction.setDescription(request.description());
        updatedTransaction.setCategory(request.category());
        updatedTransaction.setType(request.type());
        updatedTransaction.setTransactionDate(request.transactionDate());

        Transaction result = transactionService.updateTransaction(
                id, updatedTransaction, userId);

        return ResponseEntity.ok(mapToResponse(result));
    }




    // Delete transaction
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable Long id,
            @RequestParam Long userId) {

        transactionService.deleteTransaction(id, userId);

        return ResponseEntity.noContent().build();
    }




    //Get Financial Summary

    @GetMapping("/summary")
    public ResponseEntity<FinancialSummaryResponse> getFinancialSummary(
            @RequestParam Long userId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate startDate,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate endDate
    ) {
        FinancialSummaryResponse summary =
                transactionService.getFinancialSummary(
                        userId,
                        startDate,
                        endDate
                );

        return ResponseEntity.ok(summary);
    }



    // Convert Entity into Response DTO
    private TransactionResponse mapToResponse(Transaction transaction) {

        return new TransactionResponse(
                transaction.getId(),
                transaction.getAmount(),
                transaction.getDescription(),
                transaction.getCategory(),
                transaction.getType(),
                transaction.getTransactionDate(),
                transaction.getUser().getId(),
                transaction.getCreatedAt()
        );
    }
}
