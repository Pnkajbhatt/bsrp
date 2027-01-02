package in.bsrp.backend.billing.entity;


import in.bsrp.backend.identity.entity.Business;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "invoices" , indexes ={
        @Index(name = "idx_invoice_number", columnList = "invoice_number"),
        @Index(name = "idx_receipt_token", columnList = "receipt_token")
},uniqueConstraints = {
        @UniqueConstraint(name = "uk_invoice_payment",
        columnNames = "payment_id"),
        @UniqueConstraint(name = "uk_receipt_token",
                columnNames = "receipt_token"),
})
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "business_id" , nullable = false)
    private Business business;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "payment_id" , unique = true)
    private Payment payment;
    
    @Column(nullable = false , name = "invoice_number" )
    private String invoice_number;

    @Column(name = "amount_paise", nullable = false )
    private Long amount;
    
    @Column( name = "receipt_token" , nullable = false )
    private String receipt_token;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false , updatable = false)
    private Instant createdAt;
}
