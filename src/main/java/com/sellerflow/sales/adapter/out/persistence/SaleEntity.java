package com.sellerflow.sales.adapter.out.persistence;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import java.math.BigDecimal;
import java.time.Instant;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import java.util.UUID;
import com.sellerflow.sales.domain.SaleStatus;

@Entity
@Table (name = "sales")
public class SaleEntity {

    @Id
    private UUID id;
    
    @Column(name  = "seller_id", nullable = false)
    private UUID sellerId;

    @Column(name = "amount", precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private SaleStatus status; 

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected SaleEntity() {        
    }

    public SaleEntity(UUID id, UUID sellerId, BigDecimal amount, SaleStatus status, Instant createdAt){
        this.id = id;
        this.sellerId = sellerId;
        this.amount = amount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public UUID getSellerId() {
        return sellerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public SaleStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
