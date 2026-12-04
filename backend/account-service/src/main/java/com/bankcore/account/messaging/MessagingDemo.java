package com.bankcore.account.messaging;

import com.bankcore.account.service.AccountService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
@Profile("messaging-demo")
public class MessagingDemo implements CommandLineRunner {

    private final AccountService accountService;

    public MessagingDemo(AccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    public void run(String... args) {
        var sender = accountService.createAccount(
                generateIban(), "TRY");

        var receiver = accountService.createAccount(
                generateIban(), "TRY");

        accountService.deposit(
                sender.getId(), new BigDecimal("1000"));

        accountService.transfer(
                sender.getId(),
                receiver.getId(),
                new BigDecimal("300"));
    }

    private String generateIban() {
        return "TR" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 24);
    }
}