package sn.seck.customerservicediag.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "customer.params")
public record CustomerTestConfig(int x , int y) {
}
