package com.naveen.bank.transaction.controller;

import com.naveen.bank.transaction.constants.TransactionConstants;
import com.naveen.bank.transaction.dto.request.DepositRequest;
import com.naveen.bank.transaction.dto.request.TransferRequest;
import com.naveen.bank.transaction.dto.request.WithdrawRequest;
import com.naveen.bank.transaction.dto.response.TransactionResponse;
import com.naveen.bank.transaction.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(TransactionConstants.TRANSACTION_BASE_URL)
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    /**
     * Deposit Money
     */
    @PostMapping("/deposit")
    public ResponseEntity<TransactionResponse> deposit(
            @Valid @RequestBody DepositRequest request) {

        return ResponseEntity.ok(
                transactionService.deposit(request));
    }

    /**
     * Withdraw Money
     */
    @PostMapping("/withdraw")
    public ResponseEntity<TransactionResponse> withdraw(
            @Valid @RequestBody WithdrawRequest request) {

        return ResponseEntity.ok(
                transactionService.withdraw(request));
    }

    /**
     * Transfer Money
     */
    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transfer(
            @Valid @RequestBody TransferRequest request) {

        return ResponseEntity.ok(
                transactionService.transfer(request));
    }

    /**
     * Get Transaction By Id
     */
    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                transactionService.getTransactionById(id));
    }

    /**
     * Get Transaction By Reference
     */
    @GetMapping("/reference/{reference}")
    public ResponseEntity<TransactionResponse> getTransactionByReference(
            @PathVariable String reference) {

        return ResponseEntity.ok(
                transactionService.getTransactionByReference(reference));
    }

    /**
     * Get Transactions By Account
     */
    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<TransactionResponse>> getTransactionsByAccount(
            @PathVariable UUID accountId) {

        return ResponseEntity.ok(
                transactionService.getTransactionsByAccount(accountId));
    }

    /**
     * Get All Transactions
     */
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAllTransactions() {

        return ResponseEntity.ok(
                transactionService.getAllTransactions());
    }

}