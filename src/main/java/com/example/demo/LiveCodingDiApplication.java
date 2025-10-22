package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;

@SpringBootApplication
public class LiveCodingDiApplication {
    public static void main(String[] args) {
        SpringApplication.run(LiveCodingDiApplication.class, args);
    }

    @Bean
    CommandLineRunner run(ProductRepository repo, ProductService service) {
        return args -> {
            repo.save(new Product("Laptop", 1200));
            repo.save(new Product("Smartphone", 800));
            repo.save(new Product("Clavier", 100));

            System.out.println("📦 Liste des produits :");
            service.getAllProducts().forEach(
                    p -> System.out.println(p.getName() + " - " + p.getPrice() + "€")
            );
        };
    }
}
