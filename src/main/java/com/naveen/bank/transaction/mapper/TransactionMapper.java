package com.naveen.bank.transaction.mapper;

import com.naveen.bank.transaction.dto.request.DepositRequest;
import com.naveen.bank.transaction.dto.request.TransferRequest;
import com.naveen.bank.transaction.dto.request.WithdrawRequest;
import com.naveen.bank.transaction.dto.response.TransactionResponse;
import com.naveen.bank.transaction.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface TransactionMapper {

    /**
     * Deposit Request -> Transaction Entity
     */
    Transaction toEntity(DepositRequest request);

    /**
     * Withdraw Request -> Transaction Entity
     */
    Transaction toEntity(WithdrawRequest request);

    /**
     * Transfer Request -> Transaction Entity
     */
    Transaction toEntity(TransferRequest request);

    /**
     * Transaction Entity -> Response DTO
     */
    TransactionResponse toResponse(Transaction transaction);

    /**
     * Update Existing Transaction
     */
    void updateTransactionFromEntity(
            Transaction source,
            @MappingTarget Transaction target);

}