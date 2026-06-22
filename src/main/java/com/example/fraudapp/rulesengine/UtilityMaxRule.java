package com.example.fraudapp.rulesengine;

import com.example.fraudapp.enums.Category;
import com.example.fraudapp.model.Transaction;

import java.math.BigDecimal;
import java.util.Optional;

public class UtilityMaxRule implements RulesEngine{
    private static final BigDecimal MAX_TRANSACTION = new BigDecimal("5000.00");

    @Override
    public Optional<String> evaluateTransaction(Transaction transaction) {
        if(transaction.getCategory() == Category.UTILITY){
            if (transaction.getAmount().compareTo(MAX_TRANSACTION) > 0) {
                return Optional.of("Transaction total exceeds limit of R5000 (UTILITY)");
            }
        }
        return Optional.empty();
    }
}
