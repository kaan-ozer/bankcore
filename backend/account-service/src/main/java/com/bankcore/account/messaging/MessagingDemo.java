package com.bankcore.account.messaging;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MessagingDemo {

    @Bean
    public CommandLineRunner sendMessage(
            TransferEventProducer producer) {

        return args -> {
            producer.publish("Transfer completed: 300 TRY");
        };
    }
}