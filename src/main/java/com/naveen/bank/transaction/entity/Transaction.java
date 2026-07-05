package com.naveen.bank.transaction.entity;

import com.naveen.bank.transaction.enums.CurrencyType;
import com.naveen.bank.transaction.enums.TransactionStatus;
import com.naveen.bank.transaction.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transactions")
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class Transaction extends BaseEntity {

    @Column(name = "transaction_reference",
            nullable = false,
            unique = true,
            length = 30)
    private String transactionReference;

    @Column(name = "from_account_id")
    private UUID fromAccountId;

    @Column(name = "to_account_id")
    private UUID toAccountId;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_type",
            nullable = false,
            length = 30)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    @Column(name = "transaction_status",
            nullable = false,
            length = 30)
    @Builder.Default
    private TransactionStatus transactionStatus = TransactionStatus.PENDING;

    @Column(name = "amount",
            nullable = false,
            precision = 18,
            scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "currency",
            nullable = false,
            length = 10)
    @Builder.Default
    private CurrencyType currency = CurrencyType.INR;

    @Column(name = "description",
            length = 255)
    private String description;

    @Column(name = "transaction_date",
            nullable = false)
    @Builder.Default
    private LocalDateTime transactionDate = LocalDateTime.now();

}