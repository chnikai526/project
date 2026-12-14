package ca.humber.codecrafters.stockflow.model;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="products",indexes={@Index(name="idx_product_name",columnList="product_name"),@Index(name="idx_product_sku",columnList="sku")})
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="product_seq") @SequenceGenerator(name="product_seq",sequenceName="product_sequence",initialValue=1000,allocationSize=1) private Long id;
 @Column(name="product_name",nullable=false,length=120) private String name;
 @Column(nullable=false,unique=true,length=40) private String sku;
 @Column(length=500) private String description;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal price;
 @ManyToOne(optional=false,fetch=FetchType.EAGER) @JoinColumn(name="category_id",nullable=false) private Category category;
 @ManyToOne(optional=false,fetch=FetchType.EAGER) @JoinColumn(name="brand_id",nullable=false) private Brand brand;
 @ManyToOne(optional=false,fetch=FetchType.EAGER) @JoinColumn(name="supplier_id",nullable=false) private Supplier supplier;
 @Column(name="created_at",nullable=false,updatable=false) private LocalDateTime createdAt;
 @PrePersist public void setCreatedTimestamp(){ if(createdAt==null) createdAt=LocalDateTime.now(); }
 public Long getId(){return id;} public String getName(){return name;} public void setName(String x){name=x;}
 public String getSku(){return sku;} public void setSku(String x){sku=x;}
 public String getDescription(){return description;} public void setDescription(String x){description=x;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal x){price=x;}
 public Category getCategory(){return category;} public void setCategory(Category x){category=x;}
 public Brand getBrand(){return brand;} public void setBrand(Brand x){brand=x;}
 public Supplier getSupplier(){return supplier;} public void setSupplier(Supplier x){supplier=x;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
