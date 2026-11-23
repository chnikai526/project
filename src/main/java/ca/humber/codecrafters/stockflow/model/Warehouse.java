package ca.humber.codecrafters.stockflow.model;
import jakarta.persistence.*;
@Entity @Table(name="warehouses")
public class Warehouse {
 @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="warehouse_seq") @SequenceGenerator(name="warehouse_seq",sequenceName="warehouse_sequence",initialValue=1000,allocationSize=1) private Long id;
 @Column(name="warehouse_name",nullable=false,length=100) private String name;
 @Column(nullable=false,length=150) private String location;
 private Integer capacity;
 public Long getId(){return id;} public String getName(){return name;} public String getLocation(){return location;} public Integer getCapacity(){return capacity;}
}
