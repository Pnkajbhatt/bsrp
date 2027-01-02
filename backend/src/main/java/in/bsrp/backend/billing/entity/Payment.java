package in.bsrp.backend.billing.entity;


import in.bsrp.backend.identity.entity.Business;
import in.bsrp.backend.identity.entity.User;
import in.bsrp.backend.membership.entity.Subscription;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "payments",uniqueConstraints = {
        @UniqueConstraint(name = "uk_business_request_key",
        columnNames = {"business_id","request_key"}),
        @UniqueConstraint(
                name = "uk_utr_number",
                columnNames = "utr_number"
        )
},indexes = {
        @Index(name = "idx_payment_subscription",columnList = "subscription_id"),
        @Index(name = "idx_payment_business",columnList = "business_id")
})
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "business_id",nullable = false)
    private Business business;
    
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "subscription_id",nullable = false)
    private Subscription subscription;

    @Column(name = "amount_paise", nullable = false)
    private Long amount;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_mode",nullable = false)
    private PaymentMode mode;

    @Column(name = "utr_number" )
    private String utrNumber;
    
    @Column(name = "request_key", nullable = false)
    private String requestKey;
    
    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "confirmed_by",nullable = false)
    private User confirmedBy;
    
    @OneToOne(mappedBy = "payment")
    @JoinColumn(name = "invoice_id" , nullable = false)     
    private Invoice invoice;
    
    @CreationTimestamp
    @Column(name = "paid_at", nullable = false, updatable = false)
    private Instant paidAt;
}
