package sn.diag.bullingservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import sn.diag.bullingservice.entity.Customer;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {
    @GetMapping(path = "/customers/{id}")
     Customer getCustomerById(@PathVariable Long id);


    @GetMapping(path = "/customers")
    PagedModel<Customer> getAllCustomer();



}
