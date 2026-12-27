package sn.seck.customerservicediag;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import sn.seck.customerservicediag.config.CustomerTestConfig;
import sn.seck.customerservicediag.dao.CustomerRepository;
import sn.seck.customerservicediag.model.Customer;

@SpringBootApplication
@EnableConfigurationProperties(CustomerTestConfig.class)
public class CustomerServicediagApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServicediagApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
        return args -> {
            customerRepository.save(Customer.builder()
                            .name("Diagana").email("md@gmail.com").prenom("Mohamed sarr")
                            .build());
            customerRepository.save(Customer.builder()
                    .name("Saw").email("saw@gmail.com").prenom("Mohamed diop")
                    .name("kara").email("kara@gmail.com").prenom("daba sarr")
                    .build());

            customerRepository.save(Customer.builder()
                    .name("Modou").email("saw@gmail.com").prenom("Mohamed diop")
                    .name("daha").email("daha@gmail.com").prenom("daha sarr")
                    .build());
            customerRepository.findAll().forEach(System.out::println);
        };
    }

}
