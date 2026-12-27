package sn.diag.bullingservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.hateoas.PagedModel;
import sn.diag.bullingservice.dao.BillRepository;
import sn.diag.bullingservice.dao.ProductIteamRepository;
import sn.diag.bullingservice.entity.Customer;
import sn.diag.bullingservice.entity.Product;
import sn.diag.bullingservice.feign.CustomerRestClient;
import sn.diag.bullingservice.feign.ProductRestClient;
import sn.diag.bullingservice.model.Bill;
import sn.diag.bullingservice.model.ProductIteam;

import java.util.*;

@SpringBootApplication
@EnableFeignClients
public class BullingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BullingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(BillRepository billRepository, ProductIteamRepository productIteamRepository
            , CustomerRestClient customerRestClient, ProductRestClient productRestClient) {



        return args -> {
            Collection<Customer> customers = customerRestClient.getAllCustomer().getContent();
            Collection<Product> products = productRestClient.getAllProducts().getContent();

            customers.forEach(customer -> {
                Bill bill = Bill.builder()
                        .billingDate(new Date())
                        .customerId(customer.getId())
                        .build();
                billRepository.save(bill);
                products.forEach(product -> {
                    ProductIteam productIteam = ProductIteam.builder()
                            .bill(bill)
                            .productId(String.valueOf(product.getId()))
                            .quantity(1 + new Random().nextInt(20))
                            .prixunitaire(product.getPrice())
                            .build();
                    productIteamRepository.save(productIteam);
                });
            });
        };
    }
}
