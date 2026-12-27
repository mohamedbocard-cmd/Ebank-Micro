package sn.seck.gatewayeservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.ReactiveDiscoveryClient;
import org.springframework.cloud.gateway.discovery.DiscoveryClientRouteDefinitionLocator;
import org.springframework.cloud.gateway.discovery.DiscoveryLocatorProperties;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayeServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayeServiceApplication.class, args);
    }

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder){
        return builder.routes()

                .route("r1",p-> p.path("/customers/**").uri("lb://CUSTOMER-SERVICE"))
                .route("r2",p-> p.path("/products/**").uri("lb://INVENTORY-SERVICE"))
                .build();
    }


}
