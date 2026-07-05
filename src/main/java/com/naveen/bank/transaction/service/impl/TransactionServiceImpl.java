package com.naveen.bank.transaction.service.impl;

import com.naveen.bank.transaction.constants.TransactionConstants;
import com.naveen.bank.transaction.dto.request.DepositRequest;
import com.naveen.bank.transaction.dto.request.TransferRequest;
import com.naveen.bank.transaction.dto.request.WithdrawRequest;
import com.naveen.bank.transaction.dto.response.TransactionResponse;
import com.naveen.bank.transaction.entity.Transaction;
import com.naveen.bank.transaction.enums.TransactionStatus;
import com.naveen.bank.transaction.enums.TransactionType;
import com.naveen.bank.transaction.exception.TransactionNotFoundException;
import com.naveen.bank.transaction.mapper.TransactionMapper;
import com.naveen.bank.transaction.producer.*;
import com.naveen.bank.transaction.repository.TransactionRepository;
import com.naveen.bank.transaction.service.TransactionService;
import com.naveen.bank.transaction.util.TransactionUtil;
import com.naveen.bank.transaction.validation.TransactionValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository repository;
    private final TransactionMapper mapper;
    private final TransactionValidator validator;
    private final TransactionEventProducer producer;

    @Override
    public TransactionResponse deposit(DepositRequest request) {

        validator.validateDeposit(request);

        Transaction transaction = mapper.toEntity(request);

        transaction.setTransactionReference(
                TransactionUtil.generateTransactionReference());

        transaction.setTransactionType(TransactionType.DEPOSIT);
        transaction.setTransactionStatus(TransactionStatus.SUCCESS);

        Transaction saved = repository.save(transaction);

        producer.publishTransactionCreated(
                TransactionCreatedEvent.builder()
                        .transactionId(saved.getId())
                        .transactionReference(saved.getTransactionReference())
                        .toAccountId(saved.getToAccountId())
                        .amount(saved.getAmount())
                        .createdAt(LocalDateTime.now())
                        .build());

        return mapper.toResponse(saved);
    }

    @Override
    public TransactionResponse withdraw(WithdrawRequest request) {

        validator.validateWithdraw(request);

        Transaction transaction = mapper.toEntity(request);

        transaction.setTransactionReference(
                TransactionUtil.generateTransactionReference());

        transaction.setTransactionType(TransactionType.WITHDRAW);
        transaction.setTransactionStatus(TransactionStatus.SUCCESS);

        Transaction saved = repository.save(transaction);

        producer.publishTransactionCompleted(
                TransactionCompletedEvent.builder()
                        .transactionId(saved.getId())
                        .transactionReference(saved.getTransactionReference())
                        .amount(saved.getAmount())
                        .status(saved.getTransactionStatus().name())
                        .completedAt(LocalDateTime.now())
                        .build());

        return mapper.toResponse(saved);
    }

    @Override
    public TransactionResponse transfer(TransferRequest request) {

        validator.validateTransfer(request);

        Transaction transaction = mapper.toEntity(request);

        transaction.setTransactionReference(
                TransactionUtil.generateTransactionReference());

        transaction.setTransactionType(TransactionType.TRANSFER);
        transaction.setTransactionStatus(TransactionStatus.SUCCESS);

        Transaction saved = repository.save(transaction);

        producer.publishTransactionCompleted(
                TransactionCompletedEvent.builder()
                        .transactionId(saved.getId())
                        .transactionReference(saved.getTransactionReference())
                        .amount(saved.getAmount())
                        .status(saved.getTransactionStatus().name())
                        .completedAt(LocalDateTime.now())
                        .build());

        return mapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionResponse getTransactionById(UUID id) {

        Transaction transaction = repository.findById(id)
                .orElseThrow(() ->
                        new TransactionNotFoundException(
                                TransactionConstants.TRANSACTION_NOT_FOUND));

        return mapper.toResponse(transaction);
    }

    @Override
    @Transactional(readOnly = true)
    public TransactionResponse getTransactionByReference(String reference) {

        Transaction transaction = repository
                .findByTransactionReference(reference)
                .orElseThrow(() ->
                        new TransactionNotFoundException(
                                TransactionConstants.TRANSACTION_NOT_FOUND));

        return mapper.toResponse(transaction);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponse> getTransactionsByAccount(UUID accountId) {

        return repository
                .findByFromAccountIdOrToAccountId(accountId, accountId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TransactionResponse> getAllTransactions() {

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

}