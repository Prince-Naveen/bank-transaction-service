package com.naveen.bank.transaction.producer;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionCreatedEvent {

    private UUID transactionId;

    private String transactionReference;

    private UUID fromAccountId;

    private UUID toAccountId;

    private BigDecimal amount;

    private LocalDateTime createdAt;

}