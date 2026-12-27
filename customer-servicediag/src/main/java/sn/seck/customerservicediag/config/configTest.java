package sn.seck.customerservicediag.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class configTest {

    private final CustomerTestConfig customerTestConfig;

    @Value("${global.params.p1}")
    private String p1;

    @Value("${global.params.p2}")
    private String p2;

    public configTest(CustomerTestConfig customerTestConfig) {
        this.customerTestConfig = customerTestConfig;
    }

    @GetMapping(path = "/testConfig1")
    public Map<String,String> test(){
        return Map.of("p1",p1,"p2", p2);

    }

    @GetMapping(path = "/testConfig2")
    public CustomerTestConfig test2(){
        return customerTestConfig;

    }
}
