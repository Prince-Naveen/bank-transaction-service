package com.naveen.bank.transaction.service;

import com.naveen.bank.transaction.dto.request.DepositRequest;
import com.naveen.bank.transaction.dto.request.TransferRequest;
import com.naveen.bank.transaction.dto.request.WithdrawRequest;
import com.naveen.bank.transaction.dto.response.TransactionResponse;

import java.util.List;
import java.util.UUID;

public interface TransactionService {

    TransactionResponse deposit(DepositRequest request);

    TransactionResponse withdraw(WithdrawRequest request);

    TransactionResponse transfer(TransferRequest request);

    TransactionResponse getTransactionById(UUID id);

    TransactionResponse getTransactionByReference(String reference);

    List<TransactionResponse> getTransactionsByAccount(UUID accountId);

    List<TransactionResponse> getAllTransactions();

}