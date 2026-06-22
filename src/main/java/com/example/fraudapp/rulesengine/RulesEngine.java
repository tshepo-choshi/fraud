package com.example.fraudapp.rulesengine;

import com.example.fraudapp.model.Transaction;

import java.util.Optional;

public interface RulesEngine {
    Optional<String> evaluateTransaction(Transaction transaction);
}
