package sn.diag.bullingservice.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import sn.diag.bullingservice.model.ProductIteam;
@RepositoryRestResource
@Repository
public interface ProductIteamRepository extends JpaRepository<ProductIteam, Long> {
}
