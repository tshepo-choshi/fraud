package com.example.fraudapp.service;

import com.example.fraudapp.dto.TransactionDto;
import com.example.fraudapp.enums.Status;
import com.example.fraudapp.model.Transaction;
import com.example.fraudapp.repository.TransactionRepository;
import com.example.fraudapp.rulesengine.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    private final TransactionRepository repository;
    private final List<RulesEngine> rules;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
        this.rules = List.of(new TransactionMaxRule(), new EntertainmentTimeRule(), new TransferAvgRule(repository),
                new TransportationMultiTransRule(repository), new UtilityMaxRule());
    }

    public Transaction processTransaction(TransactionDto transactionDto) {
        Transaction transaction = new Transaction();
        transaction.setAmount(transactionDto.getAmount());
        transaction.setCategory(transactionDto.getCategory());
        transaction.setLocation(transactionDto.getLocation());
        transaction.setTimestamp(transactionDto.getTimestamp());
        transaction.setAccountId(transactionDto.getAccountId());
        transaction.setFraudReason("");

        transaction.setStatus(Status.CLEAN);
        List<String> violations = new ArrayList<>();

        for (RulesEngine rule : rules) {
            Optional<String> result = rule.evaluateTransaction(transaction);
            result.ifPresent(violations::add);
        }

        if (!violations.isEmpty()) {
            transaction.setStatus(Status.FLAGGED);
            transaction.setFraudReason(String.join(" | ", violations));
        }

        return repository.save(transaction);
    }

    public List<Transaction> getTransactionsByAccount(String accountId) {
        return repository.findByAccountId(accountId);
    }

    public List<Transaction> getFlaggedTransactions() {
        return repository.findByStatus(Status.FLAGGED);
    }
}
