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
public class TransactionCompletedEvent {

    private UUID transactionId;

    private String transactionReference;

    private BigDecimal amount;

    private String status;

    private LocalDateTime completedAt;

}