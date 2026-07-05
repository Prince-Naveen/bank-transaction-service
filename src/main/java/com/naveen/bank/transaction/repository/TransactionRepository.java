package com.naveen.bank.transaction.repository;

import com.naveen.bank.transaction.entity.Transaction;
import com.naveen.bank.transaction.enums.TransactionStatus;
import com.naveen.bank.transaction.enums.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    /**
     * Find by Transaction Reference
     */
    Optional<Transaction> findByTransactionReference(String transactionReference);

    /**
     * Find Transactions by From Account
     */
    List<Transaction> findByFromAccountId(UUID fromAccountId);

    /**
     * Find Transactions by To Account
     */
    List<Transaction> findByToAccountId(UUID toAccountId);

    /**
     * Find Transactions by Status
     */
    List<Transaction> findByTransactionStatus(TransactionStatus transactionStatus);

    /**
     * Find Transactions by Type
     */
    List<Transaction> findByTransactionType(TransactionType transactionType);

    /**
     * Check Duplicate Transaction Reference
     */
    boolean existsByTransactionReference(String transactionReference);

    /**
     * Find Transactions Involving an Account
     */
    List<Transaction> findByFromAccountIdOrToAccountId(
            UUID fromAccountId,
            UUID toAccountId);

}