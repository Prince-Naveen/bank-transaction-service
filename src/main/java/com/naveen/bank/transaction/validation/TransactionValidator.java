package com.naveen.bank.transaction.validation;

import com.naveen.bank.transaction.constants.TransactionConstants;
import com.naveen.bank.transaction.dto.request.DepositRequest;
import com.naveen.bank.transaction.dto.request.TransferRequest;
import com.naveen.bank.transaction.dto.request.WithdrawRequest;
import com.naveen.bank.transaction.exception.InvalidTransactionException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TransactionValidator {

    /**
     * Validate Deposit Request
     */
    public void validateDeposit(DepositRequest request) {

        if (request.getAmount() == null
                || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidTransactionException(
                    "Deposit amount must be greater than zero.");
        }
    }

    /**
     * Validate Withdraw Request
     */
    public void validateWithdraw(WithdrawRequest request) {

        if (request.getAmount() == null
                || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidTransactionException(
                    "Withdraw amount must be greater than zero.");
        }
    }

    /**
     * Validate Transfer Request
     */
    public void validateTransfer(TransferRequest request) {

        if (request.getAmount() == null
                || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {

            throw new InvalidTransactionException(
                    "Transfer amount must be greater than zero.");
        }

        if (request.getFromAccountId()
                .equals(request.getToAccountId())) {

            throw new InvalidTransactionException(
                    TransactionConstants.SAME_ACCOUNT_TRANSFER);
        }
    }

}