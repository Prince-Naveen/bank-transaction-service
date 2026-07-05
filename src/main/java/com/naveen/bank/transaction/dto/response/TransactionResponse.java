package com.naveen.bank.transaction.dto.response;

import com.naveen.bank.transaction.enums.CurrencyType;
import com.naveen.bank.transaction.enums.TransactionStatus;
import com.naveen.bank.transaction.enums.TransactionType;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {

    private UUID id;

    private String transactionReference;

    private UUID fromAccountId;

    private UUID toAccountId;

    private TransactionType transactionType;

    private TransactionStatus transactionStatus;

    private BigDecimal amount;

    private CurrencyType currency;

    private String description;

    private LocalDateTime transactionDate;

}