package in.bsrp.backend.identity.entity;

import in.bsrp.backend.billing.entity.Invoice;
import in.bsrp.backend.billing.entity.Payment;
import in.bsrp.backend.membership.entity.Customer;
import in.bsrp.backend.membership.entity.Plan;
import in.bsrp.backend.membership.entity.Subscription;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "businesses",indexes ={
        @Index(name = "idx_upi_id", columnList = "upi_id")
},uniqueConstraints = {
        @UniqueConstraint(name = "uk_business_email", columnNames = "email"),
        @UniqueConstraint(name = "uk_business_phone", columnNames = "phone")
}
)
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Business {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    
    @Column(name = "name", nullable = false)
    private String name;
    
    
    @Column(name = "email", nullable = false)
    private String email;
    

    @Column(name = "phone", nullable = false)
    private String phone;
    

    @Column(name = "upi_id", nullable = false)
    private String upi_id;
    
    
    @Column(name = "address", nullable = false)
    private String address;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;
    

}
