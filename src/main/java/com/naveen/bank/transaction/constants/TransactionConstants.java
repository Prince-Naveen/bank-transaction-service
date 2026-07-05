package com.naveen.bank.transaction.constants;

public final class TransactionConstants {

    private TransactionConstants() {
        throw new IllegalStateException("Utility class");
    }

    /*
     * API URLs
     */
    public static final String TRANSACTION_BASE_URL = "/api/v1/transactions";

    /*
     * Success Messages
     */
    public static final String TRANSACTION_CREATED_SUCCESS =
            "Transaction completed successfully.";

    public static final String DEPOSIT_SUCCESS =
            "Amount deposited successfully.";

    public static final String WITHDRAW_SUCCESS =
            "Amount withdrawn successfully.";

    public static final String TRANSFER_SUCCESS =
            "Amount transferred successfully.";

    /*
     * Error Messages
     */
    public static final String TRANSACTION_NOT_FOUND =
            "Transaction not found.";

    public static final String INVALID_TRANSACTION =
            "Invalid transaction.";

    public static final String INSUFFICIENT_BALANCE =
            "Insufficient account balance.";

    public static final String INVALID_ACCOUNT =
            "Invalid account.";

    public static final String SAME_ACCOUNT_TRANSFER =
            "Source and destination accounts cannot be the same.";

    /*
     * Kafka Topics
     */
    public static final String TRANSACTION_CREATED_TOPIC =
            "transaction-created";

    public static final String TRANSACTION_COMPLETED_TOPIC =
            "transaction-completed";

    public static final String TRANSACTION_FAILED_TOPIC =
            "transaction-failed";

    /*
     * Transaction Reference
     */
    public static final String TRANSACTION_PREFIX = "TXN";

    /*
     * Default Currency
     */
    public static final String DEFAULT_CURRENCY = "INR";

}