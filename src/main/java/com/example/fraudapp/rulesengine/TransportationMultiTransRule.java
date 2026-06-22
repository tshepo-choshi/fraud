package com.example.fraudapp.rulesengine;

import com.example.fraudapp.enums.Category;
import com.example.fraudapp.model.Transaction;
import com.example.fraudapp.repository.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class TransportationMultiTransRule implements RulesEngine {
    //if an account attempts more than 4 unique transportation transactions under R80.00
    // within a rolling 30-minute window
    private static final BigDecimal AMOUNT_LIMIT = new BigDecimal("80.00");
    private static final int TIME_WINDOW_MINUTES = 30;
    private static final int MAX_ALLOWED_TX_COUNT = 4;

    private final TransactionRepository repository;

    public TransportationMultiTransRule(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<String> evaluateTransaction(Transaction transaction) {
//        if(transaction.getCategory() == Category.TRANSPORTATION) {
//            LocalDateTime windowStart = transaction.getTimestamp().minusMinutes(TIME_WINDOW_MINUTES);
//
//            List<Transaction> pastLowValueTxList = repository.findRecentLowValueTransactions(
//                    transaction.getAccountId(),
//                    Category.TRANSPORTATION,
//                    AMOUNT_LIMIT,
//                    windowStart
//            );
//
//            int totalTransactionCount = pastLowValueTxList.size() + 1;
//
//            if (totalTransactionCount > MAX_ALLOWED_TX_COUNT) {
//                return Optional.of(String.format(
//                        "Card testing signature detected: Account executed %d low-value TRANSPORTATION " +
//                                "transactions (under R80.00) within a rolling %d-minute window.",
//                        totalTransactionCount, TIME_WINDOW_MINUTES
//                ));
//            }
//        }
        return Optional.empty();
    }
}
