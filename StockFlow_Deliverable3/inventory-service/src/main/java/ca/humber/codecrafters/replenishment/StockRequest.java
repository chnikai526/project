package ca.humber.codecrafters.replenishment;
import jakarta.persistence.*;
@Entity @Table(name="replenishment_requests")
public class StockRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=40) private String sku;
 @Column(nullable=false,length=100) private String warehouse;
 private int quantity; private int reorderLevel; private boolean completed;
 protected StockRequest(){}
 public StockRequest(RequestInput input,boolean completed){apply(input);this.completed=completed;}
 public void apply(RequestInput x){sku=x.sku().trim();warehouse=x.warehouse().trim();quantity=x.quantity();reorderLevel=x.reorderLevel();}
 public Long getId(){return id;} public String getSku(){return sku;} public String getWarehouse(){return warehouse;} public int getQuantity(){return quantity;} public int getReorderLevel(){return reorderLevel;} public boolean isCompleted(){return completed;}
 public void setCompleted(boolean value){completed=value;}
 public int getShortage(){return Math.max(0,reorderLevel-quantity);}
 public int getRecommendedUnits(){return quantity<=reorderLevel? Math.max(0,2*reorderLevel-quantity):0;}
}
