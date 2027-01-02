package in.bsrp.backend.membership.entity;

import in.bsrp.backend.billing.entity.Payment;
import in.bsrp.backend.identity.entity.Business;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;


@Entity
@Table(name = "subscriptions", indexes = {
        @Index(name = "idx_subscription_customer",
                columnList = "customer_id"),
        @Index(name = "idx_subscription_business",
                columnList = "business_id")
})
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Subscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "business_id",nullable = false)
    private Business business;
    
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;
    
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "plan_id",nullable = false)
    private Plan plan;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;
    
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false , updatable = false)
    private Instant createdAt;
}
