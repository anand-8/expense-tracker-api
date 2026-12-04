
package com.anand.expensetrackerapi.service;

import com.anand.expensetrackerapi.dto.FinancialSummaryResponse;
import com.anand.expensetrackerapi.entity.Transaction;
import org.springframework.data.domain.Page;

import java.time.LocalDate;
import java.util.List;

public interface TransactionService {

    Transaction createTransaction(
            Transaction transaction,
            Long userId
    );

    Page<Transaction> getUserTransactions(Long userId, LocalDate startDate, LocalDate endDate, int page, int size, String sortBy, String direction);

    Transaction getTransactionById(Long transactionId, Long userId);

    Transaction updateTransaction(
            Long transactionId,
            Transaction updatedTransaction,
            Long userId
    );

    void deleteTransaction(Long transactionId, Long userId);

    FinancialSummaryResponse getFinancialSummary(
            Long userId,
            LocalDate startDate,
            LocalDate endDate
    );
}
