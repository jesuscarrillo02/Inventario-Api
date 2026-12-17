package com.inventory_api.inventori_api.entity;

import java.math.*;
import java.time.Instant;
import java.util.Objects;
import jakarta.persistence.*;
import org.hibernate.annotations.Immutable;

@Entity
@Immutable
@Table(name = "inventory_movement")
public class InventoryMovement {

    public enum MovementType {
        IN, OUT, ADJUSTMENT
    }

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "movement_type", nullable = false, length = 20)
    private MovementType movementType;

    @Column(name="quantity", nullable = false, precision = 15, scale = 3)
    private BigDecimal quantity;

    @Column(name="unit_cost", nullable = false, precision = 15, scale = 2)
    private BigDecimal unitCost;

    @Column(name="total_cost", nullable = false, precision = 15, scale = 2)
    private BigDecimal totalCost;

    @Column(name="stock_before", nullable = false, precision = 15, scale = 3)
    private BigDecimal stockBefore;

    @Column(name="stock_after", nullable = false, precision = 15, scale = 3)
    private BigDecimal stockAfter;

    @Column(name="average_cost_before", nullable = false, precision = 15, scale = 2)
    private BigDecimal averageCostBefore;

    @Column(name="average_cost_after", nullable = false, precision = 15, scale = 2)
    private BigDecimal averageCostAfter;

    @Column(name="reason", length = 255)
    private String reason;

    @Column(name="document_reference", length = 100)
    private String documentReference;

    @Column(name="note", length = 500)
    private String note;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private AppUser user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "supplier_id", nullable = true)
    private Supplier supplier;

//constructores
    protected InventoryMovement(){
    }

    public InventoryMovement(
    MovementType movementType,BigDecimal quantity,BigDecimal unitCost,BigDecimal stockBefore,BigDecimal stockAfter,BigDecimal averageCostBefore,
    BigDecimal averageCostAfter,String reason,String documentReference,String note,Product product,AppUser user, Supplier supplier) 
    {
        this.movementType = Objects.requireNonNull(movementType, "El tipo de movimiento es obligatorio");
        this.quantity = Objects.requireNonNull(quantity, "La cantidad es obligatoria").setScale(3, RoundingMode.UNNECESSARY);
        this.unitCost = Objects.requireNonNull(unitCost, "El costo unitario es obligatorio").setScale(2, RoundingMode.HALF_UP);

        if (this.quantity.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero"
            );
        }

        if (this.unitCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "El costo unitario no puede ser negativo"
            );
        }

        this.totalCost = this.quantity.multiply(this.unitCost).setScale(2, RoundingMode.HALF_UP);
        this.stockBefore = Objects.requireNonNull(stockBefore);
        this.stockAfter = Objects.requireNonNull(stockAfter);
        this.averageCostBefore = Objects.requireNonNull(averageCostBefore);
        this.averageCostAfter = Objects.requireNonNull(averageCostAfter);

        if (this.stockBefore.compareTo(BigDecimal.ZERO) < 0 ||
            this.stockAfter.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "El stock no puede ser negativo"
            );
        }

        if (this.averageCostBefore.compareTo(BigDecimal.ZERO) < 0 ||
            this.averageCostAfter.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "El costo promedio no puede ser negativo"
            );
        }

        this.reason = reason;
        this.documentReference = documentReference;
        this.note = note;
        this.product = Objects.requireNonNull(product);
        this.user = Objects.requireNonNull(user);
        this.supplier = supplier;
    }

    @PrePersist
    protected void onCreate() {//inicializa las fechas
        this.createdAt = Instant.now();
    }

//getter y setter
    public Long getId() { return id;}
    public MovementType getMovementType() {return movementType;}
    public BigDecimal getQuantity() {return quantity;}
    public BigDecimal getUnitCost() {return unitCost;}
    public BigDecimal getTotalCost() {return totalCost;}
    public BigDecimal getStockBefore() {return stockBefore;}
    public BigDecimal getStockAfter() {return stockAfter;}
    public BigDecimal getAverageCostBefore() {return averageCostBefore;}
    public BigDecimal getAverageCostAfter() {return averageCostAfter;}
    public String getReason() {return reason;}
    public String getDocumentReference() {return documentReference;}
    public String getNote() {return note;}
    public Instant getCreatedAt() {return createdAt;}
    public Product getProduct() {return product;}
    public AppUser getUser() {return user;}
    public Supplier getSupplier() {return supplier;}
}