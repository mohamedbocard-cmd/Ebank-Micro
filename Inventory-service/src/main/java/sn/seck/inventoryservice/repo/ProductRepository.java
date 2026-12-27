package sn.seck.inventoryservice.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import sn.seck.inventoryservice.model.Product;
@Repository
@RepositoryRestResource
public interface ProductRepository extends JpaRepository<Product, Long> {
}
