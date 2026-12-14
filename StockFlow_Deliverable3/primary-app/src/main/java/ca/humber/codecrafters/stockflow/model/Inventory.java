package ca.humber.codecrafters.stockflow.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="inventory",uniqueConstraints=@UniqueConstraint(columnNames={"product_id","warehouse_id"}))
public class Inventory {
 @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="inv_seq") @SequenceGenerator(name="inv_seq",sequenceName="inventory_sequence",initialValue=1000,allocationSize=1) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="product_id",nullable=false) private Product product;
 @ManyToOne(optional=false) @JoinColumn(name="warehouse_id",nullable=false) private Warehouse warehouse;
 @Column(name="quantity_in_stock",nullable=false) private Integer quantityInStock;
 @Column(name="reorder_level",nullable=false) private Integer reorderLevel;
 @Column(name="last_updated",nullable=false) private LocalDateTime lastUpdated;
 public Long getId(){return id;} public Product getProduct(){return product;} public Warehouse getWarehouse(){return warehouse;}
 public Integer getQuantityInStock(){return quantityInStock;} public Integer getReorderLevel(){return reorderLevel;}
 public LocalDateTime getLastUpdated(){return lastUpdated;}
}
