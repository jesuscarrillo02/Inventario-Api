package com.inventory_api.inventori_api.entity;

import java.math.BigDecimal;
import java.time.Instant;
import jakarta.persistence.*;

@Entity
@Table(name="product")
public class Product {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sku", nullable = false, unique = true, length = 50)
    private String sku;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "unit_of_measure", nullable = false, length = 30)
    private String unitOfMeasure;

    @Column(name = "current_stock", nullable = false, precision = 15, scale = 3)
    private BigDecimal currentStock = BigDecimal.ZERO;

    @Column(name = "minimum_stock", nullable = false, precision = 15, scale = 3)
    private BigDecimal minimumStock = BigDecimal.ZERO;

    @Column(name = "average_cost", nullable = false, precision = 15, scale = 2)
    private BigDecimal averageCost = BigDecimal.ZERO;

    @Column(name = "sale_price", nullable = false, precision = 15, scale = 2)
    private BigDecimal salePrice = BigDecimal.ZERO;

    @Column(name = "active", nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    //claves foraneas
    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "primary_supplier_id", nullable = false)
    private Supplier primarySupplier;

    //Constructores
    protected Product(){
    }

    public Product(String sku, String name, String description, String unitOfMeasure, BigDecimal currentStock,
        BigDecimal minimumStock, BigDecimal averageCost, BigDecimal salePrice,  Category category, Supplier primarySupplier) {
        this.sku = sku;
        this.name = name;
        this.description = description;
        this.unitOfMeasure = unitOfMeasure;
        this.currentStock = currentStock;
        this.minimumStock = minimumStock;
        this.averageCost = averageCost;
        this.salePrice = salePrice;
        this.category = category;
        this.primarySupplier = primarySupplier;
    }

    @PrePersist
    protected void onCreate() {//inicializa las fechas
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {//cuando se actualize la fecha
        this.updatedAt = Instant.now();
    }

    //Getter and Setter
    public Long getId() {return id;}

    public String getSku() {return sku;}
    public void setSku(String sku) {this.sku = sku;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public String getUnitOfMeasure() {return unitOfMeasure;}
    public void setUnitOfMeasure(String unitOfMeasure) {this.unitOfMeasure = unitOfMeasure;}

    public BigDecimal getCurrentStock() {return currentStock;}
    public void setCurrentStock(BigDecimal currentStock) {this.currentStock = currentStock;}

    public BigDecimal getMinimumStock() {return minimumStock;}
    public void setMinimumStock(BigDecimal minimumStock) {this.minimumStock = minimumStock;}

    public BigDecimal getAverageCost() {return averageCost;}
    public void setAverageCost(BigDecimal averageCost) {this.averageCost = averageCost;}

    public BigDecimal getSalePrice() {return salePrice;}
    public void setSalePrice(BigDecimal salePrice) {this.salePrice = salePrice;}

    public boolean isActive() {return active;}
    public void setActive(boolean active) {this.active = active;}

    public Instant getCreatedAt() {return createdAt;}

    public Instant getUpdatedAt() {return updatedAt;}

    public Category getCategory() {return category;}
    public void setCategory(Category category) {this.category = category;}

    public Supplier getPrimarySupplier() {return primarySupplier;}
    public void setPrimarySupplier(Supplier primarySupplier) {this.primarySupplier = primarySupplier;}
}