package com.example.fraudapp.rulesengine;

import com.example.fraudapp.enums.Category;
import com.example.fraudapp.model.Transaction;
import com.example.fraudapp.repository.TransactionRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransferAvgRule implements RulesEngine{

    private final TransactionRepository repository;
    private final BigDecimal multiplier = new BigDecimal("1.80");

    public TransferAvgRule(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<String> evaluateTransaction(Transaction transaction) {
        if(transaction.getCategory() == Category.TRANSFER) {
            assert repository != null;
            List<Transaction> transactionList = repository.findByAccountIdAndCategory(transaction.getAccountId(), Category.TRANSFER.toString());
            BigDecimal transactionSum = BigDecimal.ZERO;

            if(!transactionList.isEmpty()) {
                for(Transaction transaction1 : transactionList) {
                    transactionSum = transactionSum.add(transaction1.getAmount());
                }
                BigDecimal transactionAvg = transactionSum.divide(new BigDecimal(transactionList.size()),2, RoundingMode.HALF_UP);

                if(transaction.getAmount().compareTo(transactionAvg.multiply(multiplier)) > 0){
                    return Optional.of("Transaction total exceeds usual average transaction amount");
                }
            }
        }
        return Optional.empty();
    }
}
