package ca.humber.codecrafters.stockflow.model;
import jakarta.persistence.*;
@Entity @Table(name="categories")
public class Category {
 @Id @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="cat_seq") @SequenceGenerator(name="cat_seq",sequenceName="category_sequence",initialValue=1000,allocationSize=1) private Long id;
 @Column(name="category_name",nullable=false,unique=true,length=80) private String name;
 @Column(length=250) private String description;
 public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
}
