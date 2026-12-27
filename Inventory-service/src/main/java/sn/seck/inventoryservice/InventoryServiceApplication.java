package sn.seck.inventoryservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import sn.seck.inventoryservice.model.Product;
import sn.seck.inventoryservice.repo.ProductRepository;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner run(ProductRepository productRepository){
        return args -> {
            productRepository.save(Product.builder()
                            .name("Ordinateur").price(6500).quantity(3)
                    .build());

            productRepository.save(Product.builder()
                    .name("MAC").price(1500000).quantity(6)
                    .build());

            productRepository.save(Product.builder()
                    .name("Gamer").price(53000).quantity(1)
                    .build());
            productRepository.findAll().forEach(System.out::println);
        };

    }

}
