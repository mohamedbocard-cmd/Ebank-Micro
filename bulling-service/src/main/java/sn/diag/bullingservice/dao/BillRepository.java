package sn.diag.bullingservice.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import sn.diag.bullingservice.model.Bill;
@Repository
@RepositoryRestResource
public interface BillRepository extends JpaRepository<Bill, Long> {
}
