package com.naveen.bank.transaction.producer;

import com.naveen.bank.transaction.constants.TransactionConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish Transaction Created Event
     */
    public void publishTransactionCreated(TransactionCreatedEvent event) {

        kafkaTemplate.send(
                TransactionConstants.TRANSACTION_CREATED_TOPIC,
                event);

        log.info("Transaction Created Event Published : {}",
                event.getTransactionReference());
    }

    /**
     * Publish Transaction Completed Event
     */
    public void publishTransactionCompleted(TransactionCompletedEvent event) {

        kafkaTemplate.send(
                TransactionConstants.TRANSACTION_COMPLETED_TOPIC,
                event);

        log.info("Transaction Completed Event Published : {}",
                event.getTransactionReference());
    }

    /**
     * Publish Transaction Failed Event
     */
    public void publishTransactionFailed(TransactionFailedEvent event) {

        kafkaTemplate.send(
                TransactionConstants.TRANSACTION_FAILED_TOPIC,
                event);

        log.info("Transaction Failed Event Published : {}",
                event.getTransactionReference());
    }

}