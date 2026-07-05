package com.naveen.bank.transaction.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class TransactionHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {

        return Health.up()
                .withDetail("Application", "Transaction Service")
                .withDetail("Status", "Running")
                .withDetail("Version", "1.0.0")
                .withDetail("Environment", "Local")
                .build();
    }

}