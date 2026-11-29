package com.tp.customerservice.config;

import com.tp.customerservice.entity.Customer;
import com.tp.customerservice.entity.CustomerSegment;
import com.tp.customerservice.entity.CustomerStatus;
import com.tp.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CustomerRepository repository;

    public DataSeeder(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        repository.saveAll(List.of(
                new Customer("Ana Gomez", "30111222", "ana.gomez@mail.com",
                        CustomerSegment.RETAIL, 720, new BigDecimal("12500.50"), CustomerStatus.ACTIVE),
                new Customer("Bruno Diaz", "28444555", "bruno.diaz@mail.com",
                        CustomerSegment.PREMIUM, 810, new BigDecimal("48200.75"), CustomerStatus.ACTIVE),
                new Customer("Carla Ruiz", "33999888", "carla.ruiz@mail.com",
                        CustomerSegment.BUSINESS, 650, new BigDecimal("7350.25"), CustomerStatus.ACTIVE)
        ));
    }
}
