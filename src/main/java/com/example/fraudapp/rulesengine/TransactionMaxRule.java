package com.example.fraudapp.rulesengine;

import com.example.fraudapp.model.Transaction;

import java.math.BigDecimal;
import java.util.Optional;

public class TransactionMaxRule implements RulesEngine {
    private static final BigDecimal MAX_TRANSACTION = new BigDecimal("99999.00");

    @Override
    public Optional<String> evaluateTransaction(Transaction transaction) {
        if (transaction.getAmount().compareTo(MAX_TRANSACTION) > 0) {
            return Optional.of("Transaction total exceeds limit of R99999");
        }
        return Optional.empty();
    }
}
