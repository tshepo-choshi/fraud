package com.example.fraudapp.rulesengine;

import com.example.fraudapp.enums.Category;
import com.example.fraudapp.model.Transaction;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.Optional;

public class EntertainmentTimeRule implements RulesEngine{
    private static final BigDecimal NIGHT_LIMIT = new BigDecimal("2500.00");
    private static final LocalTime START_TIME = LocalTime.of(1, 0);
    private static final LocalTime END_TIME = LocalTime.of(5, 0);

    @Override
    public Optional<String> evaluateTransaction(Transaction transaction) {
        if (transaction.getCategory() == Category.ENTERTAINMENT) {
            LocalTime transactionTime = transaction.getTimestamp().toLocalTime();

            boolean isLateNight = transactionTime.isAfter(START_TIME) && transactionTime.isBefore(END_TIME);

            if (isLateNight && transaction.getAmount().compareTo(NIGHT_LIMIT) > 0) {
                return Optional.of("High-value Entertainment transaction during high-risk nightlife hours (01:00am - 05:00am)");
            }
        }
        return Optional.empty();
    }
}
