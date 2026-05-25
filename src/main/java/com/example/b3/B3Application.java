package com.example.b3;

import com.example.b3.entity.Product;
import com.example.b3.entity.WarehouseKeeper;
import com.example.b3.repository.ProductRepository;
import com.example.b3.repository.WarehouseKeeperRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class B3Application {

    public static void main(String[] args) {
        SpringApplication.run(B3Application.class, args);
    }

    @Bean
    public CommandLineRunner initData(ProductRepository pRepo, WarehouseKeeperRepository wRepo) {
        return args -> {
            pRepo.save(new Product(null, "MacBook Pro", 10L, "MAC01"));
            pRepo.save(new Product(null, "Chuột Logitech", 3L, "LOG01"));
            wRepo.save(new WarehouseKeeper(null, "Trần Văn Kho", "NV01"));
        };
    }
}