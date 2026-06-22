package com.example.fraudapp.model;

import com.example.fraudapp.enums.Category;
import com.example.fraudapp.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountId;
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private Category category;

    private LocalDateTime timestamp;
    private String location;

    @Enumerated(EnumType.STRING)
    private Status status;

    private String fraudReason;

}
