package in.bsrp.backend.membership.entity;

import in.bsrp.backend.identity.entity.Business;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "plans")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "business_id",nullable = false)
    private Business business;

    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "price_paise", nullable = false )
    private Long prices;
    
    @Column(name = "duration_days", nullable = false )
    private Integer DurationInDays;
    
    
    @Column(name = "is_active", nullable = false )
    private boolean isActive;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false , updatable = false)
    private Instant createdAt;
}

