package com.example.fraudapp.controller;

import com.example.fraudapp.dto.TransactionDto;
import com.example.fraudapp.model.Transaction;
import com.example.fraudapp.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<Transaction> ingestTransaction(@RequestBody TransactionDto transactionDto) {
        Transaction processed = transactionService.processTransaction(transactionDto);
        return ResponseEntity.ok(processed);
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Transaction>> getByAccount(@PathVariable String accountId) {
        return ResponseEntity.ok(transactionService.getTransactionsByAccount(accountId));
    }

    @GetMapping("/flagged")
    public ResponseEntity<List<Transaction>> getFlagged() {
        return ResponseEntity.ok(transactionService.getFlaggedTransactions());
    }

}
