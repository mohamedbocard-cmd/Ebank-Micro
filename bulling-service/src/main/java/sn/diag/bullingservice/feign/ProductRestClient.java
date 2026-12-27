package sn.diag.bullingservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.hateoas.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import sn.diag.bullingservice.entity.Product;

@FeignClient(name = "inventory-service")
public interface ProductRestClient {
    @GetMapping(path = "/products/{id}")
     Product getProductById(@PathVariable Long id);

    @GetMapping(path = "/products")
    PagedModel<Product> getAllProducts();
}
