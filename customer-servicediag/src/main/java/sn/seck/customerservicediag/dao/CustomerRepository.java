package sn.seck.customerservicediag.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import sn.seck.customerservicediag.model.Customer;
@Repository
@RepositoryRestResource
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
