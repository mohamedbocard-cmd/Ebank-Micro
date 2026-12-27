package sn.seck.customerservicediag.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name",length = 30)
    private String name;
    @Column(unique = true)
    private String email;
    @Column(name = "prenom")
    private String prenom;
}
