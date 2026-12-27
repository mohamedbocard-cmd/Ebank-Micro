package sn.diag.bullingservice.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import sn.diag.bullingservice.entity.Customer;
import sn.diag.bullingservice.entity.Product;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Table(name = "bill")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@Entity
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class Bill{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @CreatedDate
    private Date billingDate;
    private Long customerId;
    @OneToMany(mappedBy = "bill")
    private List<ProductIteam> productIteams = new ArrayList<>();

    @Transient
    private Customer customer; /// c'est pour indiquer que l'attribue n'est pas persistant.


    @Transient
    private Product product; /// c'est pour indiquer que l'attribue n'est pas persistant.
}
