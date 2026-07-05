package com.naveen.bank.transaction.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public final class TransactionUtil {

    private TransactionUtil() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Generate Transaction Reference
     * Example : TXN8F3D2A1C
     */
    public static String generateTransactionReference() {

        return "TXN" +
                UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 8)
                        .toUpperCase();
    }

    /**
     * Generate UUID
     */
    public static UUID generateUUID() {
        return UUID.randomUUID();
    }

    /**
     * Get Current Date & Time
     */
    public static LocalDateTime currentDateTime() {
        return LocalDateTime.now();
    }

    /**
     * Current Date Time as String
     */
    public static String currentDateTimeAsString() {

        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    /**
     * Check Null or Empty
     */
    public static boolean isNullOrEmpty(String value) {

        return value == null || value.trim().isEmpty();
    }

    /**
     * Trim String
     */
    public static String trim(String value) {

        return value == null ? null : value.trim();
    }

    /**
     * Validate Positive Amount
     */
    public static boolean isValidAmount(Double amount) {

        return amount != null && amount > 0;
    }

}